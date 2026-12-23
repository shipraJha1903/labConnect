package com.labconnect.billing.repository;

import com.labconnect.billing.entity.BillingEntity;
import com.labconnect.billing.entity.BillingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BillingRepository extends JpaRepository<BillingEntity, Long> {

    List<BillingEntity> findByPatientId(Long patientId);

    Optional<BillingEntity> findByReportId(Long reportId);

    List<BillingEntity> findByPaymentStatus(BillingStatus paymentStatus);
}