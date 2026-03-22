package com.venn.velocitylimits.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LoadResponseDTO(
        String id,
        @JsonProperty("customer_id")
        String customerId,
        boolean accepted
) {}
