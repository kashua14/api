package com.absconsultation.kpi.security;

import java.security.Key;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {

	private static final Logger logger = LoggerFactory.getLogger(JwtTokenProvider.class);

	@Value("${app.jwtSecret}")
	private String jwtSecret;

	@Value("${app.jwtExpirationInMs}")
	private int jwtExpirationInMs;

	public String generateToken(Long userId, String userName, String fcmToken) {
		String jwt = null;

		try {

			Date now = new Date();
			Date expiryDate = new Date(now.getTime() + jwtExpirationInMs);

			jwt = Jwts.builder().claim("userName", userName)
					.setSubject(userName).setIssuedAt(new Date()).setExpiration(expiryDate)
					.signWith(getSignKey(),SignatureAlgorithm.HS512).compact();
			
//			jwt = Jwts.builder().claim("environment", PathEmailConstants.serverPath).claim("userName", userName)
//					.setSubject(userName).setIssuedAt(new Date()).setExpiration(expiryDate)
//					.signWith(getSignKey()).compact();

//			jwt = Jwts.builder().setSubject(Long.toString(userPrincipal.getId()) + "*" + PathEmailConstants.serverPath)
//					.setIssuedAt(new Date()).setExpiration(expiryDate).signWith(SignatureAlgorithm.HS512, jwtSecret)
//					.compact();

			
		} catch (Exception e) {

			Date now = new Date();
			Date expiryDate = new Date(now.getTime() + jwtExpirationInMs);

//			jwt = Jwts.builder().claim("environment", PathEmailConstants.serverPath).claim("userName", userName)
//					.setSubject(userName).setIssuedAt(new Date()).setExpiration(expiryDate)
//					.signWith(getSignKey()).compact();
			
			jwt = Jwts.builder().claim("userName", userName)
					.setSubject(userName).setIssuedAt(new Date()).setExpiration(expiryDate)
					.signWith(getSignKey(),SignatureAlgorithm.HS512).compact();
		}

		return jwt;
	}

	public Long getUserIdFromJWT(String token) {
		Claims claims = Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token).getBody();

		return claims.get("userId", Long.class);
	}

	public String getUserNameFromJWT(String token) {
		Claims claims = Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token).getBody();

		return claims.get("userName", String.class);
	}

	public boolean validateToken(String authToken) {
		try {

			Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(authToken);

			return true;
		} catch (SecurityException ex) {
			logger.error("Invalid JWT signature");
		} catch (MalformedJwtException ex) {
			logger.error("Invalid JWT token");
		} catch (ExpiredJwtException ex) {
			logger.error("Expired JWT token");
		} catch (UnsupportedJwtException ex) {
			logger.error("Unsupported JWT token");
		} catch (IllegalArgumentException ex) {
			logger.error("JWT claims string is empty.");
		}
		return false;
	}

//	public boolean isTokenValid(String token) {
//		try {
//
//			logger.error("token: " + token);
//
//			Claims claims = Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token).getBody();
//
//			String tokenEnvironment = claims.get("environment", String.class);
//
//			logger.error("tokenEnvironment: " + tokenEnvironment);
//			return PathEmailConstants.serverPath.equals(tokenEnvironment);
//
//		} catch (Exception e) {
//			logger.error(e.getMessage());
//			return false;
//		}
//	}

	private Key getSignKey() {
		return Keys.hmacShaKeyFor(jwtSecret.getBytes());

	}
}
