package com.example.spring_filter_tutorial.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

import static org.springframework.core.Ordered.HIGHEST_PRECEDENCE;

@Component
@Slf4j
@Order(0)
public class HeadersLoggingFilter extends OncePerRequestFilter {
//    @Override
//    public void init(FilterConfig filterConfig) throws ServletException {
//        Filter.super.init(filterConfig);
//    }

    @Override
    public void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
//        final HttpServletRequest httpRequest = (HttpServletRequest) request;
        Collections.list(request.getHeaderNames())
                .forEach(header -> {
                    log.info("Header: {}={}", header, request.getHeader(header));
                });
        chain.doFilter(request, response);
    }

//    @Override
//    public void destroy() {
//        Filter.super.destroy();
//    }
}
