package org.example.msaccount_se182727.config;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.example.msaccount_se182727.entity.Account;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtProvider {
    @Value("${app.jwt.secret}")
    private String SECRET_KEY;
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24; // 24h

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    private String convertRole(Integer roleNumber) {
        return switch (roleNumber) {
            case 1 -> "ADMINISTRATOR";
            case 2 -> "MODERATOR";
            case 3 -> "DEVELOPER";
            case 4 -> "MEMBER";
            default -> "UNKNOWN";
        };
    }

    // Sinh token
    public String generateToken(Account acc) {
        return Jwts.builder()
                .setSubject(acc.getEmail())
                .claim("role", convertRole(acc.getRole()))
                .claim("accountId", acc.getAccountId())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
}
