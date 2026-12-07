package com.vivekt.insurance.auth.web;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.vivekt.insurance.auth.account.UserAccount;
import com.vivekt.insurance.auth.account.UserAccountRepository;
import com.vivekt.insurance.auth.security.JwtTokenService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private final AuthenticationManager authenticationManager;
	private final UserAccountRepository userAccountRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtTokenService jwtTokenService;

	public AuthController(
			AuthenticationManager authenticationManager,
			UserAccountRepository userAccountRepository,
			PasswordEncoder passwordEncoder,
			JwtTokenService jwtTokenService) {
		this.authenticationManager = authenticationManager;
		this.userAccountRepository = userAccountRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtTokenService = jwtTokenService;
	}

	@PostMapping("/register")
	public void register(@Valid @RequestBody RegisterRequest request) {
		if (userAccountRepository.existsByUsername(request.username())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already registered");
		}

		userAccountRepository.save(new UserAccount(
				request.username(),
				passwordEncoder.encode(request.password()),
				"USER"));
	}

	@PostMapping("/login")
	public TokenResponse login(@Valid @RequestBody LoginRequest request) {
		Authentication authentication = authenticationManager.authenticate(
				UsernamePasswordAuthenticationToken.unauthenticated(
						request.username(), request.password()));
		String token = jwtTokenService.createToken(authentication.getName());
		return new TokenResponse(token, "Bearer", jwtTokenService.getExpirationSeconds());
	}

	public record RegisterRequest(
			@jakarta.validation.constraints.NotBlank
			@jakarta.validation.constraints.Size(min = 3, max = 100)
			String username,
			@jakarta.validation.constraints.NotBlank
			@jakarta.validation.constraints.Size(min = 12, max = 72)
			String password) {
	}

	public record LoginRequest(
			@jakarta.validation.constraints.NotBlank String username,
			@jakarta.validation.constraints.NotBlank String password) {
	}

	public record TokenResponse(String accessToken, String tokenType, long expiresIn) {
	}
}
