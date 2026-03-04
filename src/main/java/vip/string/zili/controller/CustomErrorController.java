package vip.string.zili.controller;

/**
 *
 *
 * @author Acyco
 * @create 2026-03-01 04:45
 */

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vip.string.zili.infra.response.ApiResponse;

/**
 * 自定义错误控制器
 */
@RestController
public class CustomErrorController{

    @RequestMapping(value = "/11111111rror", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse> handleError(HttpServletRequest request) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        Object message = request.getAttribute(RequestDispatcher.ERROR_MESSAGE);
        Object requestUri = request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);



        HttpStatus httpStatus;

        ApiResponse errorResponse ;
        if (status != null) {
            Integer statusCode = Integer.valueOf(status.toString());
            try {
                httpStatus = HttpStatus.valueOf(statusCode);
            } catch (Exception e) {
                httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
            }

            switch (statusCode) {
                case 404:
                   errorResponse = ApiResponse.error(statusCode, "请求路径不存在: " + requestUri);
                    break;
                case 400:
                    errorResponse = ApiResponse.error(statusCode, "请求参数错误: " + message);
                    break;
                case 500:
                    errorResponse = ApiResponse.error(statusCode, "服务器内部错误: " + message);
                    break;
                default:
                    errorResponse = ApiResponse.error(statusCode, "未知错误: " + message);
            }
        } else {
            errorResponse = ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR.value(), "未知错误: " + message);
        }
        httpStatus = HttpStatus.valueOf(errorResponse.getCode());
        return new ResponseEntity<>(errorResponse, httpStatus);
    }
}