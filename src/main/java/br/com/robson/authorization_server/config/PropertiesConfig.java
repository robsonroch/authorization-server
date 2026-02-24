package br.com.robson.authorization_server.config;

import br.com.robson.authorization_server.config.properties.DatabaseProperties;
import com.zaxxer.hikari.HikariDataSource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.io.IOException;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class PropertiesConfig {

    private final SecretManagerConfiguration secretManagerConfiguration;

    @Value("${app.aws.secretsmanager.db-secret-name:authorization-server-mysql-secret}")
    private String dbSecretName;

    @Value("${spring.datasource.url:}")
    private String fallbackUrl;

    @Value("${spring.datasource.username:}")
    private String fallbackUsername;

    @Value("${spring.datasource.password:}")
    private String fallbackPassword;

    @Value("${spring.datasource.driver-class-name:com.mysql.cj.jdbc.Driver}")
    private String fallbackDriverClassName;

    @Bean
    public DatabaseProperties databaseProperties() throws IOException {
        try {
            return secretManagerConfiguration.getSecretProperties(dbSecretName, DatabaseProperties.class);
        } catch (Exception ex) {
            log.warn("Falha ao obter segredo no Secrets Manager. Usando fallback do spring.datasource.", ex);
            DatabaseProperties fallback = new DatabaseProperties();
            fallback.setUrl(fallbackUrl);
            fallback.setUsername(fallbackUsername);
            fallback.setPassword(fallbackPassword);
            return fallback;
        }
    }

    @Bean
    public DataSource dataSource(DatabaseProperties dbProps) {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(dbProps.getUrl());
        dataSource.setUsername(dbProps.getUsername());
        dataSource.setPassword(dbProps.getPassword());
        dataSource.setDriverClassName(fallbackDriverClassName);
        return dataSource;
    }
}
