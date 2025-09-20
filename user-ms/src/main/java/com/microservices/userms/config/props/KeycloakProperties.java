package com.microservices.userms.config.props;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "keycloak")
public class KeycloakProperties {
    private String serverUrl;
    private String adminUsername;
    private String adminPassword;
    private String adminClientId;
    private String masterRealm;
    private String realm;
}
