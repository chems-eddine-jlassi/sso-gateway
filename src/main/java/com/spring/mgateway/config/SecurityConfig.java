package com.spring.mgateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;

import org.springframework.security.oauth2.client.oidc.web.server.logout.OidcClientInitiatedServerLogoutSuccessHandler;

import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizationRequestCustomizers;

import org.springframework.security.oauth2.client.web.server.DefaultServerOAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.client.web.server.ServerOAuth2AuthorizationRequestResolver;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.logout.ServerLogoutSuccessHandler;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    private final ReactiveClientRegistrationRepository reactiveClientRegistrationRepository;

    public SecurityConfig(ReactiveClientRegistrationRepository reactiveClientRegistrationRepository) {
        this.reactiveClientRegistrationRepository = reactiveClientRegistrationRepository;
    }


    @Bean
    SecurityWebFilterChain securityFilterChain(ServerHttpSecurity http,ServerOAuth2AuthorizationRequestResolver serverOAuth2AuthorizationRequestResolver) {
     return    http
                .authorizeExchange(authorize -> authorize
                        .pathMatchers("/logged-out").permitAll()
                        .anyExchange().authenticated())
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .oauth2Login(oAuth2LoginSpec -> oAuth2LoginSpec.authorizationRequestResolver(serverOAuth2AuthorizationRequestResolver))
                .oauth2Client(withDefaults())
                .logout(logoutSpec -> logoutSpec
                        .logoutUrl("/logout")
                        .logoutSuccessHandler(serverLogoutSuccessHandler(reactiveClientRegistrationRepository))

                )
                .build();
    }


    @Bean
    ServerOAuth2AuthorizationRequestResolver pkceResolver () {

        DefaultServerOAuth2AuthorizationRequestResolver resolver = new DefaultServerOAuth2AuthorizationRequestResolver(reactiveClientRegistrationRepository);
        resolver.setAuthorizationRequestCustomizer(OAuth2AuthorizationRequestCustomizers.withPkce());

        return resolver;

    }
    @Bean
    ServerLogoutSuccessHandler serverLogoutSuccessHandler (ReactiveClientRegistrationRepository repository) {
      OidcClientInitiatedServerLogoutSuccessHandler oidcClientLogoutHandler = new OidcClientInitiatedServerLogoutSuccessHandler(repository);
        oidcClientLogoutHandler.setPostLogoutRedirectUri("{baseUrl}/logged-out");
        return oidcClientLogoutHandler;
    }


}