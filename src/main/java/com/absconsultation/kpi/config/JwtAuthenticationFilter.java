package com.absconsultation.kpi.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.absconsultation.kpi.security.CustomUserDetailsService;
import com.absconsultation.kpi.security.JwtTokenProvider;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtTokenProvider tokenProvider;

	@Autowired
	private CustomUserDetailsService customUserDetailsService;

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
		return request.getServletPath().startsWith("/api/auth");

	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		try {
			String jwt = getJwtFromRequest(request);

			if (jwt == null) {
				filterChain.doFilter(request, response);
				return;
			} else {
				if (tokenProvider.validateToken(jwt)) {

					String userName = tokenProvider.getUserNameFromJWT(jwt);

					UserDetails userDetails = customUserDetailsService.loadUserByUserName(userName);

					UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
							userDetails, null, userDetails.getAuthorities());
					authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

					SecurityContextHolder.getContext().setAuthentication(authentication);

					filterChain.doFilter(request, response);
				} else {
//					response.setHeader("Location", PathEmailConstants.serverPath);
					response.setStatus(403);
				}
			}
		} catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException | SecurityException
				| LockedException | DisabledException | BadCredentialsException | IllegalArgumentException ex) {

			logger.error("Token Related Error: " + ex.getMessage());

//			response.setHeader("Location", PathEmailConstants.serverPath);
			response.setStatus(403);
		} catch (Exception exception) {

			logger.error("None token Error : " + exception.getMessage());
//
//			response.setHeader("Location", PathEmailConstants.serverPath);
			response.setStatus(503);
		}

	}

	public String getJwtFromRequest(HttpServletRequest request) {
		String bearerToken = request.getHeader("Authorization");
		if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
			return bearerToken.substring(7, bearerToken.length());
		}
		return null;
	}
}
