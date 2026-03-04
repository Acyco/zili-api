package vip.string.zili.infra.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Data;

import java.io.IOException;
import java.io.Serial;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 响应消息 先这样吧再说
 *
 * @author Acyco
 * @create 2026-03-01 19:39
 */
@Data
public class ApiResponse<T> {
    @Serial
    private static final long serialVersionUID = 1L;
    private Integer code;
    private String msg;
    private Boolean success;
    private LocalDateTime timestamp;
    private T data;

    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }


    public ApiResponse(String msg, T data) {
        this.msg = msg;
        this.data = data;
        this.code = 0;
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(Integer code, String msg, T data) {
        this.msg = msg;
        this.data = data;
        this.code = code;
        this.success = code == 0;
        this.timestamp = LocalDateTime.now();
    }

    // 成功响应
    public static <T> ApiResponse<T> ok() {
        return new ApiResponse<>(0, "ok", null);
    }

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(0, "ok", data);
    }

    public static <T> ApiResponse<T> ok(String msg, T data) {
        return new ApiResponse<>(0, msg, data);
    }


    public static <T> ApiResponse<T> error() {
        return new ApiResponse<>(1, "error", null);
    }

    public static <T> ApiResponse<T> error(String msg) {
        return new ApiResponse<>(1, msg, null);
    }

    public static <T> ApiResponse<T> error(Integer code, String msg) {
        return new ApiResponse<>(code, msg, null);
    }
}
