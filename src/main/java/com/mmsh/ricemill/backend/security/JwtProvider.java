package com.mmsh.ricemill.backend.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

@Component
public class JwtProvider{
    private final String JWT_SECRET = "7d04bfd6-46a5-4884-b4b6-a83ba791537f";
    private final String ISSUER = "mmsh_ricemill_backend";
    private final long EXPIRATION_TIME = 86400000;
    public String generateToken(String email, String companyId, String role){
        return JWT.create()
                .withSubject(email)
                .withIssuer(ISSUER)
                .withClaim("companyId", companyId)
                .withClaim("role", role)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .sign(Algorithm.HMAC256(JWT_SECRET));
    }    
    
    public DecodedJWT validateToken(String token){
        return JWT.require(Algorithm.HMAC256(JWT_SECRET))
            .withIssuer(ISSUER)
            .build()
            .verify(token);
    }

}