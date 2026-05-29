package com.weapp.API.JWT;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;

@Service
public class JwtUtil {

  private final String SECRET_STRING = "a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6";
  private final SecretKey KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes());
  private final String ROLES_CLAIM_KEY = "roles";
  List<String> roles = List.of("ROLE_ADMINA");

  public String generateToken(String username) {
    return Jwts
      .builder()
      .setSubject(username)
      .claim(ROLES_CLAIM_KEY, roles)
      .setIssuedAt(new Date())
      .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
      .signWith(KEY)
      .compact();
  }

  public Claims extractAllClaims(String token) {
    return Jwts
      .parserBuilder()
      .setSigningKey(KEY)
      .build()
      .parseClaimsJws(token)
      .getBody();
  }

  public boolean isValidToken(String token){
    return extractAllClaims(token).getExpiration().after(new Date());
  }

  public String extractUsername(String token){
    return extractAllClaims(token).getSubject();
  }

  public List<String> extractRoles(String token){
    return extractAllClaims(token).get("roles",List.class);
  }


}
