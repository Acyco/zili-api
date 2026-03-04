package vip.string.zili.infra.exception;

import java.io.Serial;

/**
 * 请求错误异常
 *
 * @author Acyco
 * @create 2026-03-01 18:02
 */
public class BadRequestException extends BaseException {
    @Serial
    private static final long serialVersionUID = 1L;

    public BadRequestException() {
    }

    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(Throwable cause) {
        super(cause);
    }

    public BadRequestException(String message, Throwable cause) {
        super(message, cause);
    }

    public BadRequestException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}