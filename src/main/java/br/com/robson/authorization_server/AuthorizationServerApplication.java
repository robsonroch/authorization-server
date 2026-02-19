package br.com.robson.authorization_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

@SpringBootApplication
@EnableFeignClients
@ComponentScan(
		basePackages = "br.com.robson.authorization_server",
		excludeFilters = @ComponentScan.Filter(
				type = FilterType.REGEX,
				pattern = "br\\.com\\.robson\\.authorization_server\\.adapters\\.in\\.rest\\.api\\..*"
		)
)
public class AuthorizationServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthorizationServerApplication.class, args);
	}

}
