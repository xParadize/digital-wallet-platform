package com.wallet.analyticsservice.service;

import com.wallet.analyticsservice.entity.TransactionEvent;
import com.wallet.analyticsservice.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;

    public void save(TransactionEvent transactionEvent) {
        log.info("transaction completed");
        transactionRepository.save(transactionEvent);
    }
}
