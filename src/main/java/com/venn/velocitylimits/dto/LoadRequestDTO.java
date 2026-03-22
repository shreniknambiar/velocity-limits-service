package com.venn.velocitylimits.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record LoadRequestDTO(
        @NotBlank
        String id,

        @JsonProperty("customer_id")
        @NotBlank
        String customerId,

        @JsonProperty("load_amount")
        @NotBlank
        String loadAmount,

        @NotBlank
        String time
) {}
