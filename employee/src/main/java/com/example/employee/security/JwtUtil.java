package com.example.employee.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
	//Every JWT has 3 parts: Header, Payload, Signature.
	//signature is created using this secret key.
	//When a client sends a JWT, the server verifies the signature with the same secret.
    private final String SECRET = "SouravGangulyfansCricketClubfans"; // 32+ chars
    
    private final long EXPIRATION = 1000 * 60 * 5; // 1000msec * 60sec * 5= 5 min

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }
    
    //SECRET.getBytes() Converts your secret string into byte[]
    //JWT library requires the secret in raw bytes, not plain text.
    //Keys.hmacShaKeyFor(...) creates cryptographic HMAC-SHA key (symmetric key) using your secret
    
    public String generateToken(String username, String role) {
        return Jwts.builder()  //Starts building a new JWT.
                .setSubject(username)//stores the unique identifier.here it is username
                .claim("role", role)//setting the role of user
                .setIssuedAt(new Date()) //When token is created
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))//add the expiration time
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)// creates the signature
                .compact();//builds the final jwt(header.payload.signature)
    }

    
    //below all methods are for validation purpsoe. Extracting the value & compairing.
    public Claims extractClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(getSigningKey())
                .build().parseClaimsJws(token).getBody();
    }

    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    public String extractRole(String token) {
        return extractClaims(token).get("role", String.class);
    }

    public boolean isTokenValid(String token) {
        try {
            extractClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}
