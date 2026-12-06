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
        String apikey = httpServletRequest.getHeader("api");

        System.out.println("System Connected!");

        String uuid = UUID.randomUUID().toString();

        httpServletResponse.setHeader("XID",uuid);

        long milisecondtime = System.currentTimeMillis();

        if (token.equals("2006") && apikey.equals("om")) {
            chain.doFilter(request,response);
            long duration = System.currentTimeMillis() - milisecondtime;
            System.out.println("System Accessed!");
            System.out.println("System Time: "+duration);
        }
        else {
            httpServletResponse.setStatus(401);
            httpServletResponse.setContentType("application/json");
            httpServletResponse.getWriter().write("{\n" +
                    "    \"message\":\"Invalid hai ye mere bhai!\"\n" +
                    "}");
            System.out.println("System Disconnected!");
        }
    }
}
