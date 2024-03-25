package com.spring.mgateway.controller;

import com.spring.mgateway.dto.TokenDto;
import com.spring.mgateway.rest_template.GetTemplate;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.reactive.result.view.RedirectView;


@Controller
@Slf4j
public class LogoutController {

    @GetMapping("logged-out")
    public RedirectView logout(@AuthenticationPrincipal OidcUser principal) {



        if (principal != null && principal.getIdToken() != null) {

            GetTemplate tokenApiClient = new GetTemplate();
            TokenDto token = new TokenDto(principal.getIdToken().getTokenValue());
            ResponseEntity<String> response = tokenApiClient.revokeTokens(token);
            log.info("Response: " + response.getBody());
        }

       RedirectView redirectView = new RedirectView();
       redirectView.setUrl("/");
       return redirectView;
    }



}
