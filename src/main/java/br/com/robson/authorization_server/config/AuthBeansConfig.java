package br.com.robson.authorization_server.config;

import br.com.robson.authorization_server.domain.port.UserRepositoryPort;
import br.com.robson.authorization_server.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class AuthBeansConfig {

    private final UserRepositoryPort userRepositoryPort;

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> userRepositoryPort.findByUsername(username)
                .map(UserPrincipal::new)
                .orElseThrow(() -> new IllegalArgumentException("usuario_nao_encontrado"));
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(provider);
    }
}
