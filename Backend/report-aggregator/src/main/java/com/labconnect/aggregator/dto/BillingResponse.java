package com.labconnect.aggregator.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillingResponse {

    @JsonProperty("id")
    private Long billingId;
    private BigDecimal amount;
    private String paymentStatus;
}
