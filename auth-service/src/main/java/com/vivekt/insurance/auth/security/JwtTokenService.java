package com.vivekt.insurance.auth.security;

import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;

@Service
public class JwtTokenService {

	private final SecretKey signingKey;
	private final long expirationSeconds;

	public JwtTokenService(
			SecretKey signingKey,
			@Value("${security.jwt.expiration-seconds:900}") long expirationSeconds) {
		this.signingKey = signingKey;
		this.expirationSeconds = expirationSeconds;
	}

	public String createToken(String username) {
		Instant issuedAt = Instant.now();
		return Jwts.builder()
				.subject(username)
				.issuer("insurance-auth-service")
				.issuedAt(Date.from(issuedAt))
				.expiration(Date.from(issuedAt.plusSeconds(expirationSeconds)))
				.signWith(signingKey)
				.compact();
	}

	public long getExpirationSeconds() {
		return expirationSeconds;
	}
}
