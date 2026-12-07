package com.weapon.filterDemo.filters;

import jakarta.servlet.*;

import java.io.IOException;


public class DummyFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println("START");
        chain.doFilter(request,response);
        System.out.println("END");
    }
}
