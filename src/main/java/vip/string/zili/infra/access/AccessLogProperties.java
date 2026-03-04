
package vip.string.zili.infra.access;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import vip.string.zili.infra.constant.PropertiesConstant;

/**
 * 访问日志过滤器配置
 *
 * @author Acyco
 * @create 2026-02-28 23:46
 */

@Data
@ConfigurationProperties(prefix = PropertiesConstant.ZILI_ACCESS_LOG_PROPERTIES)
public class AccessLogProperties {
    private boolean includeHeaders = false;
    private boolean includePayload = false;
    private boolean includeResponse = false;
    private boolean includeQueryString = false;
}