package com.example.common.config;

import io.micrometer.tracing.Tracer;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class TraceHeaderFilter extends OncePerRequestFilter {

    private final Tracer tracer;

    public TraceHeaderFilter(Tracer tracer) {
        this.tracer = tracer;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws java.io.IOException, jakarta.servlet.ServletException {

        if (tracer.currentSpan() != null) {
            response.addHeader("X-Trace-Id", tracer.currentSpan().context().traceId());
            response.addHeader("X-Span-Id", tracer.currentSpan().context().spanId());
        }
        filterChain.doFilter(request, response);
    }
}
