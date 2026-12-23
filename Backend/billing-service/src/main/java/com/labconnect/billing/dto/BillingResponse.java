package com.labconnect.billing.dto;

import com.labconnect.billing.entity.BillingStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillingResponse {

    private Long id;
    private Long patientId;
    private Long reportId;
    private BigDecimal amount;
    private BillingStatus paymentStatus;
    private LocalDateTime paymentDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}