package com.labconnect.patient.controller;

import com.labconnect.patient.dto.PatientRequest;
import com.labconnect.patient.dto.PatientResponse;
import com.labconnect.patient.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public PatientResponse createPatient(
            @Valid @RequestBody PatientRequest request) {
        return patientService.createPatient(request);
    }

    @GetMapping("/{patientId}")
    public PatientResponse getPatientById(
            @PathVariable Long patientId) {
        return patientService.getPatientById(patientId);
    }

    @GetMapping
    public List<PatientResponse> getAllPatients() {
        return patientService.getAllPatients();
    }

    @PutMapping("/{patientId}")
    public PatientResponse updatePatient(
            @PathVariable Long patientId,
            @Valid @RequestBody PatientRequest request) {
        return patientService.updatePatient(patientId, request);
    }

    @DeleteMapping("/{patientId}")
    public void deletePatient(@PathVariable Long patientId) {
        patientService.deletePatient(patientId);
    }
}