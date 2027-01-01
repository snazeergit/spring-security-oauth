package com.booking.spring_security_oauth.controller;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OpsController {

    @GetMapping("/public")
    public String publicAPI() {
        return "**publicAPI";
    }

    @GetMapping("/private")
    public String privateAPI(OAuth2AuthenticationToken token) {
        return "<h2>Authenticated using "+ token.getPrincipal().getAttribute("email")+"</h2>";
    }
}
