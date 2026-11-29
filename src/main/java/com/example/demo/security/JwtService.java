
package com.example.demo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration-ms}")
    private long expirationMs;

    // Convert Base64 secret into a cryptographic signing key
    private SecretKey getSigningKey() {

        byte[] keyBytes = Decoders.BASE64.decode(secret);

        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Generate JWT token for an authenticated user
    public String generateToken(UserDetails userDetails) {

        long currentTime = System.currentTimeMillis();

        return Jwts.builder()

                // Username stored in JWT subject
                .subject(userDetails.getUsername())

                // Store user's role as a claim
                .claim(
                        "role",
                        userDetails.getAuthorities()
                                .stream()
                                .findFirst()
                                .orElseThrow()
                                .getAuthority()
                )

                // Token creation time
                .issuedAt(new Date(currentTime))

                // Token expiration time
                .expiration(new Date(currentTime + expirationMs))

                // Sign the token
                .signWith(getSigningKey())

                // Build compact JWT string
                .compact();
    }

    // Extract username from JWT
    public String extractUsername(String token) {

        return extractAllClaims(token).getSubject();
    }

    // Validate token against user and expiration
    public boolean isTokenValid(
            String token,
            UserDetails userDetails) {

        String username = extractUsername(token);

        return username.equals(userDetails.getUsername())
                && extractAllClaims(token)
                .getExpiration()
                .after(new Date());
    }

    // Parse and verify JWT signature
    private Claims extractAllClaims(String token) {

        return Jwts.parser()

                .verifyWith(getSigningKey())

                .build()

                .parseSignedClaims(token)

                .getPayload();
    }
}
