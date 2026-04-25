package com.springBootApplication.Java_SpringBoot_Project.Utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JWTUtil {

    private final String SECURT = "my-super-securt-key-that-is-long-enough-123456@!#";
    private final SecretKey key= Keys.hmacShaKeyFor(SECURT.getBytes());
    private final long EXPIRATION_TIME=1000*60*60;
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                 .signWith(key, SignatureAlgorithm.HS256)
                .compact();


    }

    public String extractUsername(String token){

        return getClaims(token).getSubject();
    }

    private Claims getClaims(String token) {
        Claims body= Jwts.parserBuilder().setSigningKey(key).build()
                 .parseClaimsJwt(token).getBody();
        return body;
    }

    public boolean validateToken(String username, UserDetails userDetails, String token) {

       return username.equals(userDetails.getUsername()) && !isTokenExpried(token);
    }

    private boolean isTokenExpried(String token){
     return getClaims(token).getExpiration().before(new Date());
    }
}
