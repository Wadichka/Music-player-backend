package com.tihonov.musicPlayer.security;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        //System.out.println(request.getPathInfo());
        final String requestTokenHeader = request.getHeader("Authorization");

        System.out.println("#################");
        System.out.println(requestTokenHeader);
        System.out.println("#################");

        String username = null;
        String jwtToken = null;

        // JWT находится в формате "Bearer token". Убираем слово Bearer и получаем только токен
        if (requestTokenHeader != null && requestTokenHeader.startsWith("Bearer ")) {
            jwtToken = requestTokenHeader.substring(7);
            System.out.println("!!!!!!!!!!!!!!!!!!!!!!!");
            System.out.println(jwtToken);
            System.out.println("!!!!!!!!!!!!!!!!!!!!!!!");
            try {
                username = jwtTokenUtil.extractUsername(jwtToken);
            } catch (IllegalArgumentException e) {
                System.out.println("Невозможно получить JWT Token");
            } catch (ExpiredJwtException e) {
                System.out.println("JWT Token истек");
            }
        } else {
            logger.warn("JWT Token не начинается с Bearer String");
        }

        if (username != null && jwtTokenUtil.validateToken(jwtToken, username)) {
            // Проверка прошла успешно
            // Здесь можно добавить логику, например, авторизацию пользователя, если нужно
            @SuppressWarnings("unchecked")
            String authorities = (String) jwtTokenUtil.extractAllClaims(jwtToken).get("authorities");
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                    username, null, new ArrayList<>(Collections.singleton(new SimpleGrantedAuthority(authorities))));
            SecurityContextHolder.getContext().setAuthentication(auth);
        }
        chain.doFilter(request, response);
    }

}