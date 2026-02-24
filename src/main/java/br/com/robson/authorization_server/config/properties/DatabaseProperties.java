package br.com.robson.authorization_server.config.properties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DatabaseProperties {
    private String url;
    private String username;
    private String password;
}
