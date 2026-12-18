package com.vivekt.insurance.auth.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;

import org.junit.jupiter.api.Test;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

class JwtTokenServiceTest {

	@Test
	void createsSignedTokenWithExpectedSubjectIssuerAndExpiry() {
		var signingKey = Keys.hmacShaKeyFor(new byte[32]);
		var tokenService = new JwtTokenService(signingKey, 900);
		Instant beforeCreation = Instant.now();

		String token = tokenService.createToken("alice");
		var claims = Jwts.parser()
				.verifyWith(signingKey)
				.build()
				.parseSignedClaims(token)
				.getPayload();

		assertEquals("alice", claims.getSubject());
		assertEquals("insurance-auth-service", claims.getIssuer());
		assertTrue(claims.getExpiration().toInstant().isAfter(beforeCreation.plusSeconds(899)));
	}
}
