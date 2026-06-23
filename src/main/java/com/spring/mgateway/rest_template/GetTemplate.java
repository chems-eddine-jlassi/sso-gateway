package com.spring.mgateway.rest_template;

import com.spring.mgateway.dto.TokenDto;
import com.spring.mgateway.exception.RevokeTokenException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

public class GetTemplate {
    private final RestTemplate restTemplate;
    public GetTemplate() {
        this.restTemplate = new RestTemplate();
    }

    public ResponseEntity<String> revokeTokens(TokenDto token) {


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);


        URI uri = UriComponentsBuilder.fromUriString("http://localhost:8081")
                .path("/revoke/token")
                .build()
                .toUri();
        headers.add("tokenId", token.tokenId());

        RequestEntity<Void> requestEntity = new RequestEntity<>(headers, HttpMethod.GET, uri);

        try {
            return restTemplate.exchange(requestEntity, String.class);
        } catch (Exception e) {

            throw new RevokeTokenException("Error occurred when calling the endpoint: " + e.getMessage());
        }
    }

}
