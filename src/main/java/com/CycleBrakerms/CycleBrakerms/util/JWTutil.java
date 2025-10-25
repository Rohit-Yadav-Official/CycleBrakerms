package com.CycleBrakerms.CycleBrakerms.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.function.Function;


@Service
public class JWTutil {

  //  private String secretKey = "SfgSHY73737696989869867867878hgkhggkghkjgljgljJDHDjdfnf83753D";

    @Value("${jwt.secret}")
    private String secretKey;

        //claims.put("sub", username);


    private SecretKey getKey() {
        byte [] bytee= Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(bytee);
    }

    public Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public String getRoleFromToken(String token) {
        Claims claims = getClaims(token);
        // Extract the role from the token as a string
        return claims.get("roles", String.class); // "roles" claim contains the role (e.g., "ROLE_USER")
    }

    public String extractRole(String token) {
        Claims claims = getClaims(token);
        return claims.get("roles", String.class); // Extract the role claim
    }
    public String extractUserName(String token) {
        // extract the username from jwt token
        return extractClaim(token, Claims::getSubject);
    }
    private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        final Claims claims = getClaims(token);
        return claimResolver.apply(claims);
    }







    public void validateToken(String token) {
       Jwts.parser().setSigningKey(getKey()).build().parseClaimsJws(token);
        //return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }



}
