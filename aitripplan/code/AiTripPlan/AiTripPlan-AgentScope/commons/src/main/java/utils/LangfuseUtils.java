package utils;

import io.agentscope.core.tool.Toolkit;
import io.agentscope.core.tool.mcp.McpClientWrapper;

/**
 * author: lhh
 * description: Agent Tool 工具类
 * date: 2026
 */

@Service
@slf4j
public class LangfuseUtils {

    private TelemetryTracer langfuseTracer;

    @Resource
    private Properties properties;

    // 初始化 LangFuse Agent观测
    public TelemetryTracer initLangfuseTracing() {

        String endpoint = properties.getEndpoint();
        String authHeader = getAuthHeader();

        // 创建TelemetryTracer并配置Langfuse
        TelemetryTracer langfuseTracer = TelemetryTracer.builder()
                .endpoint(endpoint)
                .addHeader("Authorization", authHeader)
                .build();

        return langfuseTracer;
    }

    /**
     * author: lhh
     * description: 构建LangFuse的认证头
     * @param :
     * @return java.lang.String
     */
    private String getAuthHeader() {

        String publicKey = properties.getPublicKey();
        String secretKey = properties.getSecretKey();

        String credentials = publicKey + ":" + secretKey;
        String authHeader = "Basic " +
                Base64.getEncoder().encodeToString(credentials.getBytes());

        return authHeader;
    }
}
