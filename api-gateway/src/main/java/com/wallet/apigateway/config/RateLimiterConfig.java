package com.wallet.apigateway.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class RateLimiterConfig implements GlobalFilter, Ordered {
    private final ReactiveStringRedisTemplate redisTemplate;

    @Value("${rate-limiter.window-seconds}")
    private int windowSeconds;

    @Value("${rate-limiter.max-requests}")
    private int maxRequests;

    private final RedisScript<Long> script = RedisScript.of(
            new ClassPathResource("rate_limiter.lua"),
            Long.class
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String ip = Objects.requireNonNull(exchange.getRequest().getRemoteAddress()).getAddress().getHostAddress();
        String key = "rate_limiter:" + ip;

        String nowMillis = String.valueOf(Instant.now().toEpochMilli());
        String windowMillis = String.valueOf(windowSeconds * 1000L);
        String limit = String.valueOf(maxRequests);

        return redisTemplate.execute(script,
                List.of(key),
                List.of(windowMillis, limit, nowMillis)
        ).next().flatMap(result -> {
            if (result == 0L) {
                exchange.getResponse().setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
                return exchange.getResponse().setComplete();
            }
            return  chain.filter(exchange);
        });
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
