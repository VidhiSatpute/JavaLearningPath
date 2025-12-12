package com.example.demo.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import java.util.Date;
import java.util.List;

public class JwtUtil {
    private final Algorithm algorithm;
    private final long expiryMillis;

    public JwtUtil(String secret, long expiryMillis) {
        this.algorithm = Algorithm.HMAC256(secret);
        this.expiryMillis = expiryMillis;
    }

    public String generateToken(String username, List<String> roles) {
        return JWT.create()
                .withSubject(username)
                .withClaim("roles", roles)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + expiryMillis))
                .sign(algorithm);
    }

    public DecodedJWT verifyToken(String token) {
        return JWT.require(algorithm).build().verify(token);
    }

    public List<String> extractRoles(DecodedJWT jwt) {
        return jwt.getClaim("roles").asList(String.class);
    }
}
