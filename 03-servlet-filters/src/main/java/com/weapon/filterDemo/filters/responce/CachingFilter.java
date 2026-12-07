package com.weapon.filterDemo.filters.responce;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.util.UUID;

//@Component
//@Order(2)
public class CachingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;

        ContentCachingResponseWrapper wrapper = new ContentCachingResponseWrapper(httpServletResponse);

        String uuid = UUID.randomUUID().toString();

        chain.doFilter(request,wrapper);

        byte[] wrapperOG = wrapper.getContentAsByteArray();

        String original = new String(wrapperOG);

        String modified = """
                
                {
                "original":%s,
                "appID":%s,
                "founder":"Om Borse"
                }
                """.formatted(original,uuid);

        wrapper.resetBuffer();

        wrapper.getWriter().write(modified);
        wrapper.copyBodyToResponse();

    }
}
