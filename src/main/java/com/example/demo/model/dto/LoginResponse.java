
package com.example.demo.model.dto;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {
}
