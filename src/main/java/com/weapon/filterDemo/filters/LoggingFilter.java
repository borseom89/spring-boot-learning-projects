package com.weapon.filterDemo.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(1)
public class LoggingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;

        String token = httpServletRequest.getHeader("token");

        System.out.println("System Connected!");

        String uuid = UUID.randomUUID().toString();

        httpServletResponse.setHeader("XID",uuid);

        if (token.equals("2006")) {
            chain.doFilter(request,response);
            System.out.println("System Accessed!");
        }
        else {
            httpServletResponse.setStatus(401);
            System.out.println("System Disconnected!");
        }
    }
}
