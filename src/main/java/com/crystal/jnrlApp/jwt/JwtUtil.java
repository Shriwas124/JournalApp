package com.crystal.jnrlApp.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {


    private static final Key SECRET_KEY =
            Keys.hmacShaKeyFor("yash_super_long_secret_key_for_jwt_123456".getBytes());

    //generate a token for given username
    public String generateToken(String username){
        return Jwts.builder()
                .setSubject(username)  // who is this token for

                .setIssuedAt(new Date())  //when token created

                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 *60))
                //1 hour valid

                .signWith(SECRET_KEY,SignatureAlgorithm.HS256)//sign with secret key

                .compact();//build token string

    }

    //rread username for token
    public String extractUsername(String token){
        return
                extractAllClaims(token).getSubject();
    }

    //check if token is expired
    public boolean isTokenExpired(String token){
        return extractAllClaims(token).getExpiration()
                .before(new  Date());
    }

    //Internal : read all data (claims) from token
    public Claims extractAllClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)//use same secret
                .build()
                .parseClaimsJws(token)//parse token
                .getBody();//return data
    }
}
