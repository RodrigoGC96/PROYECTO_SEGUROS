package com.rodrigo.springboot.project.services;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.rodrigo.springboot.project.entities.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {

    //Clave secreta (codificado en Base64)
    public static final String SECRET = "5367566859703373367639792F423F452848284D6251655468576D5A71347437";

    //Creamos token (usamos email como username)
    /* public String generateToken(String email) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, email);    
    } */

    //Crea token usando email como subject y rol en los claims.
    public String generateToken(User user){
        Map<String, Object> claims = new HashMap<>();
        //Añadimos el rol al payload
        claims.put("role", user.getRole().name());
        //El subject será el email (username)
        return createToken(claims, user.getEmail());
    }


    private String createToken(Map<String, Object> claims, String email){
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getSignKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    //Devuelve el email porque éste es el subject elegido
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    //extrae el rol del claim "role"
    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }


    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims,T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }


    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public boolean validateToken(String token, UserDetails userDetails){
        String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }


}
