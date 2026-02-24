package br.com.robson.authorization_server.config;

import java.io.IOException;
import java.util.Base64;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.client.builder.AwsClientBuilder;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.secretsmanager.AWSSecretsManager;
import com.amazonaws.services.secretsmanager.AWSSecretsManagerClientBuilder;
import com.amazonaws.services.secretsmanager.model.GetSecretValueRequest;
import com.amazonaws.services.secretsmanager.model.GetSecretValueResult;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecretManagerConfiguration {

    @Value("${app.aws.secretsmanager.endpoint:http://localhost:4566}")
    private String endpoint;

    @Value("${app.aws.secretsmanager.region:us-east-1}")
    private String region;

    @Value("${app.aws.secretsmanager.access-key:test}")
    private String accessKey;

    @Value("${app.aws.secretsmanager.secret-key:test}")
    private String secretKey;

    public <T> T getSecretProperties(String secretKeyName, Class<T> clazz) throws IOException {
        return getSecret(secretKeyName, clazz);
    }

    private <T> T getSecret(String secretId, Class<T> clazz) throws IOException {
        AWSSecretsManager client = AWSSecretsManagerClientBuilder.standard()
            .withEndpointConfiguration(new AwsClientBuilder.EndpointConfiguration(endpoint, region))
            .withCredentials(new AWSStaticCredentialsProvider(new BasicAWSCredentials(accessKey, secretKey)))
            .build();

        GetSecretValueRequest getSecretValueRequest = new GetSecretValueRequest().withSecretId(secretId);
        GetSecretValueResult getSecretValueResult = client.getSecretValue(getSecretValueRequest);

        String secretString;
        if (getSecretValueResult.getSecretString() != null) {
            secretString = getSecretValueResult.getSecretString();
        } else {
            secretString = new String(Base64.getDecoder().decode(getSecretValueResult.getSecretBinary().array()));
        }
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
        return mapper.readValue(secretString, clazz);
    }
}
