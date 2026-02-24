package br.com.robson.authorization_server.config;

import java.util.Set;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Data;

@Data
@ConfigurationProperties(prefix = "admin")
public class AdminProperties {

    private Set<String> criticalPermissions;
}
