
package com.hasan.config;

import java.io.InputStream;
import java.security.interfaces.RSAPublicKey;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.converter.RsaKeyConverters;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public RSAPublicKey rsaPublicKey() throws Exception {
		ClassPathResource resource = new ClassPathResource("keys/public-key.pem");

		try (InputStream inputStream = resource.getInputStream()) {
			return RsaKeyConverters.x509().convert(new java.io.ByteArrayInputStream(inputStream.readAllBytes()));
		}
	}

	@Bean
	public JwtDecoder jwtDecoder(RSAPublicKey rsaPublicKey) {
		return NimbusJwtDecoder.withPublicKey(rsaPublicKey).build();
	}

	@Bean
	public JwtAuthenticationConverter jwtAuthenticationConverter() {
		JwtAuthenticationConverter converter = new JwtAuthenticationConverter();

		converter.setJwtGrantedAuthoritiesConverter(jwt -> {
			String role = jwt.getClaimAsString("role");

			if (role == null || role.isBlank()) {
				return List.of();
			}

			return List.of(new SimpleGrantedAuthority("ROLE_" + role));
		});

		return converter;
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http,
			JwtAuthenticationConverter jwtAuthenticationConverter) throws Exception {

		http.csrf(AbstractHttpConfigurer::disable)
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth

						.requestMatchers(org.springframework.http.HttpMethod.GET, "/api/loans/my-loans")
						.hasRole("CUSTOMER")

						.requestMatchers(org.springframework.http.HttpMethod.POST, "/api/loans/apply")
						.hasRole("CUSTOMER")

						.requestMatchers(org.springframework.http.HttpMethod.POST, "/api/loans/*/repay")
						.hasRole("CUSTOMER")

						.requestMatchers(org.springframework.http.HttpMethod.GET, "/api/loans/my-loans")
						.hasRole("CUSTOMER")

						.requestMatchers(org.springframework.http.HttpMethod.GET, "/api/loans/all")
						.hasAnyRole("LOAN_OFFICER", "ADMIN")

						.requestMatchers(org.springframework.http.HttpMethod.GET, "/api/loans/customer/*")
						.hasAnyRole("CUSTOMER", "LOAN_OFFICER", "ADMIN")

						.requestMatchers(org.springframework.http.HttpMethod.PUT, "/api/loans/*/approve",
								"/api/loans/*/reject", "/api/loans/*/disburse", "/api/loans/*/close")
						.hasAnyRole("LOAN_OFFICER", "ADMIN")

						.anyRequest().authenticated())
				.oauth2ResourceServer(
						oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter)));

		return http.build();
	}
}
