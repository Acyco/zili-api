package vip.string.zili.util;

import jakarta.servlet.http.HttpServletRequest;
import vip.string.zili.infra.constant.HttpHeaderConstant;

import java.util.UUID;

/**
 *
 *
 * @author Acyco
 * @create 2026-02-28 17:39
 */
public class WebUtils {
    public static String getRequestId(HttpServletRequest request) {
        String requestId = request.getHeader(HttpHeaderConstant.X_REQUEST_ID);
        // todo check requestId
        if (requestId == null) {
            requestId = UUID.randomUUID().toString();
        }
        return requestId;
    }
}
