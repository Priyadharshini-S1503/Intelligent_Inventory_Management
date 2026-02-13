package com.inventra.inventra.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.inventra.inventra.model.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

@Component
public class JWTUtility {

    private final SecretKey key =
            Keys.secretKeyFor(SignatureAlgorithm.HS256);

    private final long EXPIRATION = 86400000; // 1 day


    // Generate JWT using EMAIL
    public String generateToken(User user){

        return Jwts.builder()

                .setSubject(user.getEmail()) // ✅ USE EMAIL

                .setIssuedAt(new Date())

                .setExpiration(
                        new Date(System.currentTimeMillis() + EXPIRATION)
                )

                .signWith(key)

                .compact();
    }


    // Get Email from Token
    public String getEmailFromToken(String token){

        return Jwts.parserBuilder()

                .setSigningKey(key)

                .build()

                .parseClaimsJws(token)

                .getBody()

                .getSubject();
    }
}
