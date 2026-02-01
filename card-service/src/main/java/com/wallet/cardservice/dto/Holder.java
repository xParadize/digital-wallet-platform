package com.wallet.cardservice.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record Holder(
        String name,
        String lastname,
        UUID id
) {
}
