package com.example.Interceptor.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class AuthFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request
            , HttpServletResponse response
            , FilterChain filterChain) throws ServletException, IOException {

        String auth = request.getHeader("auth");

        if (!auth.equals("123")) {
            System.out.println("Not Logged!");
            return;
        }

        System.out.println("\n\n\n\n");
        System.out.println("Welcome To App!");
        filterChain.doFilter(request,response);

    }
}
