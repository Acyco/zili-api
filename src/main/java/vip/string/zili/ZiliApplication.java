package vip.string.zili;

import liquibase.util.NetUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.web.ServerProperties;
import org.springframework.boot.autoconfigure.web.servlet.error.ErrorMvcAutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import vip.string.zili.infra.response.ApiResponse;
import vip.string.zili.util.NetUtils;

import java.util.Arrays;
import java.util.Objects;

@Slf4j
@SpringBootApplication(exclude = {ErrorMvcAutoConfiguration.class})
@RequiredArgsConstructor
@RestController
public class ZiliApplication implements ApplicationRunner {

  private final ServerProperties serverProperties;
	public static void main(String[] args) {
		SpringApplication.run(ZiliApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
        return args -> {
            log.debug("----------------------------------------------");
            for (var beanDefinitionName : ctx.getBeanDefinitionNames()) {
                log.debug("BeanName: {}", beanDefinitionName);
            }
            log.info("ActiveProfiles: {}", Arrays.toString(ctx.getEnvironment().getActiveProfiles()));

        };
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String host = Objects.requireNonNull(NetUtils.getLocalHost()).getHostAddress();
        Integer port = serverProperties.getPort();
        String contextPath = serverProperties.getServlet().getContextPath();
        log.info("http://{}:{}{}", host,port, contextPath!=null?contextPath:"");
    }


    @GetMapping("/")
    public ApiResponse<String> index() {
        return ApiResponse.ok("%s service started successfully.".formatted("zili"), null);
    }
    @GetMapping("/.well-known/appspecific/com.chrome.devtools.json")
    public ResponseEntity<String> chromeDevToolsConfig() {
        String config = """
        {
            "name": "zili",
            "short_name": "zili"
        }
        """;
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(config);
    }
}
