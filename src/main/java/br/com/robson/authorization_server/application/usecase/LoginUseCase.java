package br.com.robson.authorization_server.application.usecase;

import java.time.Duration;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import br.com.robson.authorization_server.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.server.authorization.OAuth2AuthorizationService;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.OAuth2Authorization;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2RefreshToken;
import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso de login first-party com emissão de tokens.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class LoginUseCase {

    private static final Duration ACCESS_TOKEN_TTL = Duration.ofMinutes(15);
    private static final Duration REFRESH_TOKEN_TTL = Duration.ofDays(30);

    private final AuthenticationManager authenticationManager;
    private final RegisteredClientRepository registeredClientRepository;
    private final OAuth2AuthorizationService authorizationService;
    private final AuthorizationServerSettings authorizationServerSettings;
    private final JwtEncoder jwtEncoder;

    @Transactional
    public TokenResult execute(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password));

        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();
        RegisteredClient registeredClient = registeredClientRepository.findByClientId("robsonsso-client");
        if (registeredClient == null) {
            throw new IllegalStateException("client_nao_configurado");
        }

        Instant issuedAt = Instant.now();
        Instant accessExpiresAt = issuedAt.plus(ACCESS_TOKEN_TTL);
        Instant refreshExpiresAt = issuedAt.plus(REFRESH_TOKEN_TTL);

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(authorizationServerSettings.getIssuer())
                .issuedAt(issuedAt)
                .expiresAt(accessExpiresAt)
                .subject(principal.getUserId().toString())
                .audience(java.util.List.of("robsonsso"))
                .claim("preferred_username", principal.getUsername())
                .claim("email", principal.getEmail())
                .claim("roles", principal.getRoleNames())
                .claim("permissions", principal.getPermissionNames())
                .claim("jti", UUID.randomUUID().toString())
                .build();

        JwsHeader headers = JwsHeader.with(() -> "RS256").build();
        Jwt jwt = jwtEncoder.encode(JwtEncoderParameters.from(headers, claims));

        OAuth2AccessToken accessToken = new OAuth2AccessToken(
                OAuth2AccessToken.TokenType.BEARER,
                jwt.getTokenValue(),
                issuedAt,
                accessExpiresAt,
                registeredClient.getScopes());

        OAuth2RefreshToken refreshToken = new OAuth2RefreshToken(
                UUID.randomUUID().toString(),
                issuedAt,
                refreshExpiresAt);

        OAuth2Authorization authorization = OAuth2Authorization.withRegisteredClient(registeredClient)
                .principalName(principal.getUsername())
                .authorizationGrantType(new AuthorizationGrantType("password"))
                .authorizedScopes(registeredClient.getScopes())
                .attribute(Authentication.class.getName(), authentication)
                .token(accessToken, metadata -> metadata.put("claims", jwt.getClaims()))
                .refreshToken(refreshToken)
                .build();

        authorizationService.save(authorization);

        log.info("Login OK. sub={}, jti={}, exp={}", principal.getUserId(), claims.getId(), accessExpiresAt);

        return new TokenResult(accessToken.getTokenValue(), refreshToken.getTokenValue(), ACCESS_TOKEN_TTL.toSeconds());
    }

    public record TokenResult(String accessToken, String refreshToken, long expiresIn) {
    }
}
