package vip.string.zili.infra.exception;

import java.io.Serial;

/**
 * 自定义异常的基类
 *
 * @author Acyco
 * @create 2026-03-01 17:59
 */

public class BaseException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = 1L;

    public BaseException() {
    }

    public BaseException(String message) {
        super(message);
    }

    public BaseException(Throwable cause) {
        super(cause);
    }

    public BaseException(String message, Throwable cause) {
        super(message, cause);
    }

    public BaseException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
