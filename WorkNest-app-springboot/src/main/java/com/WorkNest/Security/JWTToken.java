package com.WorkNest.Security;

import java.security.Key;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.WorkNest.Entity.UserAuth;
import com.WorkNest.Enum.*;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTToken {

	private final Key key;
	private final long expairToken=1000L*60*60*24;
	
	public JWTToken() {
		String secret= System.getenv("JWT_SECRET");
		if(secret==null || secret.isEmpty() || secret.getBytes(StandardCharsets.UTF_8).length < 32) {
			// generate a secure random key if none provided or too short
			key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
			System.out.println("[JWTToken] Generated random signing key because JWT_SECRET was missing or too short.");
		} else {
			key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		}
	}
	
	public String generateToken(UserAuth username) {
		
		Set<Permission> permissions= PermissionConfig.getPermission().get(username.getRole());
		
		Date now =new Date();
		Date expire= new Date(now.getTime()+expairToken);
		
		return Jwts.builder()
				.setSubject(username.getUserOfficialEmail())
				.claim("role", username.getRole().name())
				.claim("permission", permissions != null ? permissions.stream().map(Enum::name).collect(Collectors.toList()) : java.util.Collections.emptyList())
				.setIssuedAt(now)
				.setExpiration(expire)
				.signWith(key,SignatureAlgorithm.HS256)
				.compact();
	}

	public boolean validToken(String token) {
		try {
			Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
			return true;
			
		} catch (JwtException e) {
			return false;
			
		}
		
	}
	
	public Claims getClaim(String token) {
		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
	}
	public String getUserEmail(String token) {
		return getClaim(token).getSubject();
	}
	
	public String extractToken(String header) {
		if(header!=null && header.startsWith("Bearer ") ) {
			return header.substring(7);
		}
		return null;
	}

}