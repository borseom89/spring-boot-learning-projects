package com.weapon.filterDemo.filters.request;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

//@Component
public class RequestFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        ContentCachingRequestWrapper wrapper = new ContentCachingRequestWrapper(request,1024 * 100);

        filterChain.doFilter(wrapper,response);
        byte[] content = wrapper.getContentAsByteArray();
        if (content.length > 0) {
            String body = new String(content,StandardCharsets.UTF_8);
            System.out.println("CODE: "+body);
        }

    }
}