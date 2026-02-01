package com.wallet.cardservice.feign.user;

import com.wallet.cardservice.dto.Holder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
public class UserServiceFeignFallback implements UserFeignClient {
    @Override
    public ResponseEntity<Holder> getCardHolder(UUID userId) {
        log.warn("User service is unavailable. Returning fallback holder from getCardHolder().");
        Holder fallbackHolder = Holder.builder()
                .id(userId)
                .name("Unknown")
                .lastname("Unknown")
                .build();
        return ResponseEntity.ok(fallbackHolder);
    }
}
