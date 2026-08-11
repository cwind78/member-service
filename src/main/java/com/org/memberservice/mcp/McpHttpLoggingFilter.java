package com.org.memberservice.mcp;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class McpHttpLoggingFilter extends OncePerRequestFilter {

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !request.getRequestURI().equals("/mcp");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        long startedAt = System.nanoTime();
        log.info("MCP HTTP REQUEST method={} uri={} contentType={} remote={}",
                request.getMethod(), request.getRequestURI(), request.getContentType(), request.getRemoteAddr());
        try {
            filterChain.doFilter(request, response);
            long elapsedMs = (System.nanoTime() - startedAt) / 1_000_000;
            log.info("MCP HTTP RESPONSE method={} uri={} status={} elapsedMs={}",
                    request.getMethod(), request.getRequestURI(), response.getStatus(), elapsedMs);
        } catch (Exception exception) {
            long elapsedMs = (System.nanoTime() - startedAt) / 1_000_000;
            log.error("MCP HTTP ERROR method={} uri={} elapsedMs={} exception={}",
                    request.getMethod(), request.getRequestURI(), elapsedMs, exception.getClass().getName(), exception);
            throw exception;
        }
    }
}
