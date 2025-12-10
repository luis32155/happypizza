package com.pizza.authusersms.application.service;

import com.pizza.authusersms.domain.model.User;
import com.pizza.authusersms.domain.repository.UserRepository;
import com.pizza.authusersms.expose.web.LoginResponse;
import com.pizza.authusersms.expose.web.UserResponse;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtEncoder jwtEncoder;
    private final BCryptPasswordEncoder passwordEncoder; // inyectado

    @Value("${security.jwt.expiration-seconds:3600}")
    private long expirationSeconds;

    public Mono<UserResponse> register(User user) {
        return Mono.fromCallable(() -> {
            String encoded = passwordEncoder.encode(user.getPassword());
            user.setPassword(encoded);
            if (user.getCreatedAt() == null) {
                user.setCreatedAt(LocalDateTime.now());
            }
            User saved = userRepository.save(user);
            return toUserResponse(saved);
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<LoginResponse> login(String email, String password) {
        return Mono.fromCallable(() -> userRepository.findByEmail(email))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(optional -> optional
                        .map(Mono::just)
                        .orElseGet(() -> Mono.error(new RuntimeException("INVALID_CREDENTIALS"))))
                .flatMap(user -> Mono.fromCallable(() -> {
                    if (!passwordEncoder.matches(password, user.getPassword())) {
                        throw new RuntimeException("INVALID_CREDENTIALS");
                    }
                    String token = generateToken(user);
                    return LoginResponse.builder()
                            .token(token)
                            .user(toUserResponse(user))
                            .build();
                }).subscribeOn(Schedulers.boundedElastic()));
    }

    public Flux<UserResponse> findAll() {
        return Mono.fromCallable(userRepository::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable)
                .map(this::toUserResponse);
    }

    private String generateToken(User user) {
        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(user.getEmail())
                .issuedAt(now)
                .expiresAt(now.plus(expirationSeconds, ChronoUnit.SECONDS))
                .claim("userId", user.getId())
                .claim("name", user.getName())
                .build();

        // 👇 Header con algoritmo HS256
        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();

        return jwtEncoder
                .encode(JwtEncoderParameters.from(jwsHeader, claims))
                .getTokenValue();
    }

    private UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
