package com.labconnect.report.repository;

import com.labconnect.report.entity.ReportEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<ReportEntity, Long> {
    List<ReportEntity> findByPatientId(Long patientId);

    List<ReportEntity> findByDoctorId(Long doctorId);
}