package com.wallet.authservice.feign;

import com.wallet.authservice.entity.UnverifiedUser;
import com.wallet.authservice.exception.ServiceUnavailableException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UserServiceFeignFallback implements UserFeignClient {
    @Override
    public ResponseEntity<HttpStatus> saveUser(UnverifiedUser unverifiedUser) {
        log.error("User service is unavailable. Cannot save user from saveUser().");
        throw new ServiceUnavailableException("User Service unavailable, please try again later");
    }

    @Override
    public boolean existsByEmailOrPhone(String email, String phone) {
        log.warn("User service is unavailable. Returning true from existsByEmailOrPhone().");
        return true;
    }
}