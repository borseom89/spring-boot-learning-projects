package com.weapon.filterDemo.filters.responce;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

//@Component
//@Order(1)
public class AutheticationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;

        try {
            String token = httpServletRequest.getHeader("token");
            if (token==null || !token.equals("123")) {
                System.out.println("OOPS! Wrong token!");

                httpServletResponse.getWriter().write("""
                        {
                        "message":"wrong token! brother!"
                        }
                        """);
                return;
            }

            String uid = UUID.randomUUID().toString();

            httpServletResponse.setHeader("uuid",uid);

            chain.doFilter(request,response);
        } catch (Exception e) {
            System.out.println("Null Pointer Exception!");
            System.out.println("Error: "+e.getLocalizedMessage());
        }

    }
}
