package vip.string.zili.infra.access;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.util.ContentCachingRequestWrapper;
import vip.string.zili.infra.exception.BaseException;
import vip.string.zili.util.WebUtils;


import java.io.IOException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;

/**
 *
 *
 * @author Acyco
 * @create 2026-02-28 17:33
 */
@Slf4j
public class AccessFilter extends OncePerRequestFilter {
    private static final int MAX_PAYLOAD_LENGTH = 1024;
    private static final int MAX_REQUEST_LENGTH = 1024;
    @Getter
    private int maxPayloadLength = MAX_PAYLOAD_LENGTH;
    @Getter
    private int maxRequestLength = MAX_REQUEST_LENGTH;

    @Getter
    private final Set<String> maskHeaders = new HashSet<>();
    private final HandlerExceptionResolver resolver;

    private AccessLogProperties config;

    public AccessFilter(HandlerExceptionResolver resolver, AccessLogProperties config) {
        this.resolver = resolver;
        this.config = config;

    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        var startTime = System.nanoTime();
        MDC.put("traceId", WebUtils.getRequestId(request));
        request = tryWrapRequest(request);
        log.info(createIncomeMsg(request));
/*   if (request.getContentLength() > getMaxRequestLength()) {
            return request;
        }
        boolean isFirstRequest = request.getAttribute(ContentCachingRequestWrapper.REQUEST_WRAPPER_ATTRIBUTE) == null;

*/
        try {
            filterChain.doFilter(request, response);
        } catch (Throwable throwable) {
            if  (throwable instanceof Exception e) {
                resolver.resolveException(request, response, null, e);
            } else {
                resolver.resolveException(request, response, null, new BaseException(throwable));
            }
        } finally {
            log.info(createOutcomeMsg(request, response, startTime));
        }

    }

    private String createIncomeMsg(HttpServletRequest request) {
        var incomeMsg = new StringBuilder().append(" ").append(request.getMethod()).append(" | ");
        incomeMsg.append(request.getRequestURI()).append(" | ");
        if  (config.isIncludeQueryString()) {
            incomeMsg.append("").append(request.getQueryString());
            incomeMsg.append(" | ");
        }
       if  (config.isIncludeHeaders()) {
           HttpHeaders headers = new ServletServerHttpRequest(request).getHeaders();
           if (!getMaskHeaders().isEmpty()) {
               Enumeration<String> headerNames = request.getHeaderNames();
               while (headerNames.hasMoreElements()) {
                   String headerName = headerNames.nextElement();
                   if (getMaskHeaders().contains(headerName)) {
                       headers.set(headerName, "******");
                   }
               }
           }
           incomeMsg.append("headers=").append(headers);
        }
       return incomeMsg.toString();
    }

    private String createOutcomeMsg(HttpServletRequest request, HttpServletResponse response, long startTime) {
        var elapsedInMillis = (System.nanoTime() - startTime) / 1_000_000;
        var outcomeMsg = new StringBuilder()
                .append("Outcome Response: ")
                .append("elapsed=")
                .append(elapsedInMillis)
                .append(", ")
                .append("method=")
                .append(request.getMethod())
                .append(", ")
                .append("uri=").append(request.getRequestURI());
        outcomeMsg.append(", ");
        outcomeMsg.append("status=").append(response.getStatus());
        outcomeMsg.append(", ");
        outcomeMsg.append("time=").append(System.nanoTime() - startTime);
        outcomeMsg.append(", ");
        if (config.isIncludeResponse()) {
            outcomeMsg.append("body=").append(response.getContentType());
        }
        return outcomeMsg.toString();
    }
    private HttpServletRequest tryWrapRequest(HttpServletRequest request) {
        if (!config.isIncludePayload()) {
            return request;
        }
        return new ContentCachingRequestWrapper(request);
    }

}
