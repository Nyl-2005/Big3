package com.campus.gatewayserver.filter;

import com.campus.commons.constant.CommonConstant;
import com.campus.commons.util.JwtUtil;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

/**
 * 全局鉴权过滤器
 * 对请求进行 JWT 鉴权
 */
// @Component 暂时禁用，先让基本路由工作
public class AuthFilter implements GlobalFilter, Ordered {

    private final ReactiveStringRedisTemplate redisTemplate;

    public AuthFilter(ReactiveStringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // 白名单路径，不需要鉴权
    private static final List<String> WHITE_LIST = Arrays.asList(
            "/api/user/login",
            "/api/user/register",
            "/api/article/list",
            "/api/article/detail",
            "/api/comment/list",
            "/api/search",
            "/api/ai"
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // 检查是否是白名单路径
        if (isWhiteList(path)) {
            return chain.filter(exchange);
        }

        // 获取 Token
        String token = getToken(request);
        if (token == null || token.isEmpty()) {
            return unauthorized(exchange, "未登录或Token已过期");
        }

        // 验证 Token
        try {
            if (!JwtUtil.validateToken(token)) {
                return unauthorized(exchange, "Token已过期或无效");
            }

            Long userId = JwtUtil.getUserId(token);

            // 验证 Redis 中的 Token
            String redisTokenKey = "user:token:" + userId;
            return redisTemplate.opsForValue().get(redisTokenKey)
                    .flatMap(redisToken -> {
                        if (!token.equals(redisToken)) {
                            return unauthorized(exchange, "Token已失效，请重新登录");
                        }
                        // Token 有效，将用户信息添加到请求头
                        ServerHttpRequest modifiedRequest = request.mutate()
                                .header("userId", String.valueOf(userId))
                                .header("username", JwtUtil.getUsername(token))
                                .build();
                        return chain.filter(exchange.mutate().request(modifiedRequest).build());
                    })
                    .switchIfEmpty(unauthorized(exchange, "Token已失效，请重新登录"));
        } catch (Exception e) {
            return unauthorized(exchange, "Token验证失败");
        }
    }

    /**
     * 检查是否是白名单路径
     */
    private boolean isWhiteList(String path) {
        return WHITE_LIST.stream().anyMatch(path::startsWith);
    }

    /**
     * 从请求头获取 Token
     */
    private String getToken(ServerHttpRequest request) {
        String authHeader = request.getHeaders().getFirst(CommonConstant.AUTHORIZATION_HEADER);
        if (authHeader != null && authHeader.startsWith(CommonConstant.TOKEN_PREFIX)) {
            return authHeader.substring(CommonConstant.TOKEN_PREFIX.length());
        }
        return null;
    }

    /**
     * 返回未授权响应
     */
    private Mono<Void> unauthorized(ServerWebExchange exchange, String message) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        response.getHeaders().set(HttpHeaders.CONTENT_TYPE, "application/json;charset=UTF-8");
        String body = String.format("{\"code\":401,\"message\":\"%s\",\"data\":null}", message);
        return response.writeWith(Mono.just(response.bufferFactory().wrap(body.getBytes())));
    }

    @Override
    public int getOrder() {
        return -100;
    }
}
