package com.wallet.transactionservice.feign.analytics;

import com.wallet.transactionservice.dto.CategorySpendingReportRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AnalyticsServiceFeignFallback implements AnalyticsFeignClient {
    @Override
    public ResponseEntity<String> analyzeExpenses(CategorySpendingReportRequest request) {
        log.warn("Analytics service is unavailable. Returning fallback response from analyzeExpenses().");
        return ResponseEntity.ok("Unable to analyze expenses at this time.");
    }
}
