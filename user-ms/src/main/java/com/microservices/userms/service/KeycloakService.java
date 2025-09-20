package com.microservices.userms.service;

import com.microservices.userms.config.props.KeycloakProperties;
import com.microservices.userms.dto.request.LoginRequest;
import com.microservices.userms.dto.request.UserRequest;
import jakarta.ws.rs.core.HttpHeaders;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.util.Collections;

import static org.keycloak.OAuth2Constants.*;

@Service
@RequiredArgsConstructor
public class KeycloakService {
    private final Keycloak keycloak;
    private final RestClient restClient;
    private final KeycloakProperties keycloakProperties;

    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void createUser(UserRequest request) {
        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(request.getPassword());
        credential.setTemporary(false);

        UserRepresentation user = new UserRepresentation();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEnabled(true);
        user.setCredentials(Collections.singletonList(credential));

        keycloak.realm(keycloakProperties.getRealm())
                .users()
                .create(user);
    }

    public AccessTokenResponse refreshToken(String refreshToken) {
        return requestToken(null, refreshToken, REFRESH_TOKEN);
    }

    public AccessTokenResponse login(LoginRequest request) {
        return requestToken(request.getUsername(), request.getPassword(), PASSWORD);
    }

    private AccessTokenResponse requestToken(String usernameOrToken, String secretOrRefresh, String grantType) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add(CLIENT_ID, keycloakProperties.getAdminClientId());
        formData.add(GRANT_TYPE, grantType);

        if (grantType.equals(PASSWORD)) {
            formData.add(USERNAME, usernameOrToken);
            formData.add(PASSWORD, secretOrRefresh);
        } else {
            formData.add(REFRESH_TOKEN, secretOrRefresh);
        }

        return restClient.post()
                .uri(keycloakProperties.getServerUrl() + "/realms/" + keycloakProperties.getRealm() + "/protocol/openid-connect/token")
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .body(formData)
                .retrieve()
                .body(AccessTokenResponse.class);
    }
}
