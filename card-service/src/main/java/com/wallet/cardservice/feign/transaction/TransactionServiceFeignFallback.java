package com.wallet.cardservice.feign.transaction;

import com.wallet.cardservice.dto.TransactionDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
public class TransactionServiceFeignFallback implements TransactionFeignClient {
    @Override
    public List<String> getLastUsedCardNumbers(UUID userId, int offset, int limit) {
        log.warn("Transaction service is unavailable. Returning empty list from getLastUsedCardNumbers().");
        return List.of();
    }

    @Override
    public List<TransactionDto> getRecentTransactions(String cardNumber, int count) {
        log.warn("Transaction service is unavailable. Returning empty list from getRecentTransactions().");
        return Collections.emptyList();
    }
}