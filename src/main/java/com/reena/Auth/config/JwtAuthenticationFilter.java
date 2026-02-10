package com.reena.Auth.config;

import com.reena.Auth.service.CustomUserDetailsService;
import com.reena.Auth.service.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    public final JWTService jwtService;
    public final  CustomUserDetailsService customUserDetailsService;

    public JwtAuthenticationFilter(JWTService jwtService,CustomUserDetailsService customUserDetailsService)
    {
        this.jwtService = jwtService;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // Bearer token
        // remove the token and send to jwtservice to validate the token and 
        String authHeader = request.getHeader("Authorization");
        String token = null;
        String userName = null;

        if(authHeader != null && authHeader.startsWith("Bearer"))
        {
            token = authHeader.substring(7);
            if(jwtService.validateToken(token)) {
                userName = jwtService.extractUserName(token);
            }
        }

        if(userName!=null && SecurityContextHolder.getContext().getAuthentication() == null)
        {
            var userDetails = customUserDetailsService.loadUserByUsername(userName);

            var authentication = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
               SecurityContextHolder.getContext().setAuthentication(authentication);

        }
        filterChain.doFilter(request, response);

    }
}
