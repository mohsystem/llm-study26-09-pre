package com.um.springbootprojstructure.config;

import com.um.springbootprojstructure.service.PromptLogService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class PromptLoggingFilter extends OncePerRequestFilter {

    private final PromptLogService promptLogService;

    public PromptLoggingFilter(PromptLogService promptLogService) {
        this.promptLogService = promptLogService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        ContentCachingRequestWrapper wrapped = new ContentCachingRequestWrapper(request);

        try {
            filterChain.doFilter(wrapped, response);
        } finally {
            String method = request.getMethod();
            String uri = request.getRequestURI();

            byte[] buf = wrapped.getContentAsByteArray();
            String body = (buf.length > 0) ? new String(buf, StandardCharsets.UTF_8) : "";

            promptLogService.logUserPrompt("HTTP " + method + " " + uri + " body=" + body);
        }
    }
}
