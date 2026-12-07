package com.weapon.filterDemo.filters.responce;

import jakarta.servlet.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

//@Component
//@Order(3)
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println("Logged In: "+ LocalDateTime.now());
        chain.doFilter(request,response);
        System.out.println("Logged Out: "+LocalDateTime.now());
    }
}
