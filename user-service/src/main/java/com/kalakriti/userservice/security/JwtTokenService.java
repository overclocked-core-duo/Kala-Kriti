package com.kalakriti.userservice.security;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import com.kalakriti.sharedlibrary.security.JwtProperties;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtTokenService {

    private final JwtProperties jwtProperties;
    private final byte[] secret;

    public JwtTokenService(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
        Assert.hasText(jwtProperties.getSecret(), "kalakriti.security.jwt.secret must be configured");
        this.secret = jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8);
    }

    public String generateToken(UserDetails userDetails) {
        return generateToken(userDetails, Map.of());
    }

    public String generateToken(UserDetails userDetails, Map<String, Object> additionalClaims) {
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(jwtProperties.getExpirationSeconds());

        var builder = Jwts.builder()
                .id(UUID.randomUUID().toString())
                .subject(userDetails.getUsername())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiresAt));

        if (additionalClaims != null && !additionalClaims.isEmpty()) {
            additionalClaims.forEach(builder::claim);
        }

        if (userDetails.getAuthorities() != null && !userDetails.getAuthorities().isEmpty()) {
            var roles = userDetails.getAuthorities().stream()
                    .map(grantedAuthority -> grantedAuthority.getAuthority())
                    .filter(authority -> authority != null && !authority.isBlank())
                    .distinct()
                    .toList();
            builder.claim("roles", roles);
        }

        return builder
                .signWith(Keys.hmacShaKeyFor(resolveSecret()), Jwts.SIG.HS256)
                .compact();
    }

    public Instant getExpirationInstant(String token) {
        Claims claims = parseClaims(token);
        Date expiration = claims.getExpiration();
        return expiration != null ? expiration.toInstant() : Instant.now();
    }

    public String getSubject(String token) {
        return parseClaims(token).getSubject();
    }

    private Claims parseClaims(String token) {
    return Jwts.parser()
        .verifyWith(Keys.hmacShaKeyFor(resolveSecret()))
        .build()
        .parseSignedClaims(token)
        .getPayload();
    }

    private byte[] resolveSecret() {
        return secret.clone();
    }
}
