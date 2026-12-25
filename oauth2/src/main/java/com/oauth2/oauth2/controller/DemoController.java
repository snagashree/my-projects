package com.oauth2.oauth2.controller;

import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

	@GetMapping("/")
	public String home() {
		return """
	               <h2>Spring Boot 4.x OAuth2 POC</h2>
	               <p><a href="/profile">Login &amp; View Profile</a></p>
	               <p><a href="/tokens">View Tokens (Requires Login)</a></p>
	               """;
	}
	
	@GetMapping("/profile")
	public Map<String, Object> profile(Authentication authentication) {
		Object principal = authentication.getPrincipal();
		if(principal instanceof OidcUser oidcUser) {
			return Map.of(
					"name", oidcUser.getFamilyName(),
					"email", oidcUser.getEmail(),
					"subject_id", oidcUser.getSubject(),
					"issuer", oidcUser.getIssuer().toString(),
					"all_claims", oidcUser.getClaims());
		}
		
		if (principal instanceof Jwt jwt) {
	        return Map.of(
	            "auth_type", "bearer_jwt",
	            "name", String.valueOf(jwt.getClaim("name")),
	            "email", String.valueOf(jwt.getClaim("email")),
	            "subject_id", jwt.getSubject(),
	            "all_claims", jwt.getClaims()
	        );
	    }

	    throw new IllegalStateException("Unsupported principal type: " + principal.getClass());
		
	}
	
	@GetMapping("/tokens")
	public Map<String, Object> tokens(
			@RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient authorizedClient,
			@AuthenticationPrincipal OidcUser oidcUser) {
		return Map.of(
				"client_name", authorizedClient.getClientRegistration().getClientName(),
				"access_token_value", authorizedClient.getAccessToken().getTokenValue(),
				"access_token_scopes", authorizedClient.getAccessToken().getScopes(),
				"access_token_expires_at", authorizedClient.getAccessToken().getExpiresAt(),
				"id_token_value", oidcUser.getIdToken().getTokenValue()
				);
	}
}
