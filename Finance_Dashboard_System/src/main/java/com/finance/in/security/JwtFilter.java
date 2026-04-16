package com.finance.in.security;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.finance.in.entity.User;
import com.finance.in.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter
{
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private UserRepository  userRepo;
	
	protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException
	{
		String header = req.getHeader("Authorization");
		if(header!=null && header.startsWith("Bearer"))
		{
			String token=header.substring(7);
			String email=jwtUtil.extractEmail(token);
			User user=userRepo.findByEmail(email).orElse(null);
			if(user!=null)
			{
				UsernamePasswordAuthenticationToken auth =
					    new UsernamePasswordAuthenticationToken(
					        email,
					        null,
					        List.of(new SimpleGrantedAuthority(user.getRole().toString())));

					SecurityContextHolder.getContext().setAuthentication(auth);
			}
		}
		chain.doFilter(req,res);
	}
}
