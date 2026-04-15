package com.recipe.manager.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;
import java.util.Date;

@Service
public class JwtService {
    // ENTFERNE die Ausrufezeichen! Verwende nur Buchstaben und Zahlen
    private static final String SECRET = "mySuperSecretKeyForJWTThatIsAtLeast256BitsLong123456789";
    private static final long EXPIRATION_TIME = 86400000; // 24 Stunden

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET.getBytes())  // ← getBytes() hinzufügen!
                .compact();
    }

    public String extractUsername(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET.getBytes())  // ← getBytes() hinzufügen!
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .setSigningKey(SECRET.getBytes())  // ← getBytes() hinzufügen!
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}