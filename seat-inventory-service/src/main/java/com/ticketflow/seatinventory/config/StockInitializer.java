package com.ticketflow.seatinventory.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

@Configuration
public class StockInitializer {

    @Bean
    CommandLineRunner initStock(StringRedisTemplate redis) {
        return args -> {
            initStockIfAbsent(redis, "session-123", "VIP", 100);
            initStockIfAbsent(redis, "session-123", "STANDARD", 200);
            initStockIfAbsent(redis, "session-456", "VIP", 50);
            initStockIfAbsent(redis, "session-456", "STANDARD", 150);
            initStockIfAbsent(redis, "session-789", "VIP", 75);
            initStockIfAbsent(redis, "session-789", "STANDARD", 125);
        };
    }

    private void initStockIfAbsent(StringRedisTemplate redis, String sessionId, String category, int total) {
        String key = "seats:" + sessionId + ":" + category;
        Boolean exists = redis.hasKey(key);
        if (Boolean.FALSE.equals(exists)) {
            redis.opsForHash().put(key, "available", String.valueOf(total));
            redis.opsForHash().put(key, "total", String.valueOf(total));
            System.out.println("Initialized stock: " + key + " = " + total);
        }
    }
}