package vip.string.zili.controller;

import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import vip.string.zili.infra.exception.BusinessException;
import vip.string.zili.infra.response.IgnoreResponseWrapper;

import java.time.LocalDateTime;
import java.util.Map;

/**
 *
 *
 * @author Acyco
 * @create 2026-02-28 17:09
 */
@RestController
public class HomeController {
    @Value("${welcome.content}")
    private String welcomeContent;


    @GetMapping("/ignore")
    @IgnoreResponseWrapper
    public String ignore(){
        return "ignore---------------";
    }

    @GetMapping("/ex")
    @ResponseBody
    public String ex(){
//        throw new RuntimeException("测试");
        throw new BusinessException("测试");
    }
    @GetMapping("/api/test")
    @ResponseBody
    public Map<String, Object> test() {
        // 这里会自动序列化为JSON返回给客户端
        return Map.of("page", "haha", "test",null);
    }
    @GetMapping("/api/test2")
    @ResponseBody
    public Test test2() {
        // 这里会自动序列化为JSON返回给客户端
        return new Test("acyco", null, LocalDateTime.now());
    }
    record Test(String name, String age, LocalDateTime time) {
    }
}
