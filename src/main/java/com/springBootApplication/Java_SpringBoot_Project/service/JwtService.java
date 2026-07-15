package com.springBootApplication.Java_SpringBoot_Project.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.security.KeyRep;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import static java.security.KeyRep.Type.SECRET;

@Component
public class JwtService {

    public static final String SECRET="53FF4BJFSN38575JD8HBF84JFUEK88R8639EHF8WHF7KQF7J7TEJKE7KQI";


    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token){
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
     final Claims claims=extractAllClaims(token);
     return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJwt(token)
                .getBody();
    }

        private Boolean isTokenExpired(String token){
          return extractExpiration(token).before(new Date());
        }

        public Boolean validateToken(String token, UserDetails userDetails){
          final String username=extractUsername(token);
          return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
        }



    public String generateToken(String userName){
        Map<String, Object> claims= new HashMap<>();
        return createToken(claims,userName);
                
    }

    private String createToken(Map<String, Object> claims, String userName) {
      return Jwts.builder()
              .setClaims(claims)
                .setSubject(userName)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*30))
                .signWith(getSignKey(), SignatureAlgorithm.HS256).compact();

    }

    private Key getSignKey() {
        byte[] keyBytes= Decoders.BASE64.decode(SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
