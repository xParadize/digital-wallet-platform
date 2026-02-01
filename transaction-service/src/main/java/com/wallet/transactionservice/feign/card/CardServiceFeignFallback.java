package com.wallet.transactionservice.feign.card;

import com.wallet.transactionservice.dto.CardInfoDto;
import com.wallet.transactionservice.exception.ServiceUnavailableException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Component
public class CardServiceFeignFallback implements CardFeignClient {
    @Override
    public ResponseEntity<CardInfoDto> getCardByNumber(String number) {
        log.error("Card service is unavailable. Returning exception from getCardByNumber().");
        throw new ServiceUnavailableException("Unable to retrieve card information at this time.");
    }

    @Override
    public ResponseEntity<HttpStatus> createPayment(String cardNumber, UUID userId, BigDecimal amount) {
        log.error("Card service is unavailable. Returning exception from createPayment().");
        throw new ServiceUnavailableException("Unable to process payment at this time.");
    }
}
