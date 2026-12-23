package com.labconnect.patient.service;

import com.labconnect.patient.dto.PatientRequest;
import com.labconnect.patient.dto.PatientResponse;
import com.labconnect.patient.entity.PatientEntity;
import com.labconnect.patient.exception.BadRequestException;
import com.labconnect.patient.exception.ResourceNotFoundException;
import com.labconnect.patient.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    public PatientResponse createPatient(PatientRequest request) {

        if (patientRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Patient with this email already exists");
        }

        if (patientRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new BadRequestException("Patient with this phone number already exists");
        }

        PatientEntity patient = modelMapper.map(request, PatientEntity.class);

        PatientEntity savedPatient = patientRepository.save(patient);

        return modelMapper.map(savedPatient, PatientResponse.class);
    }

    public PatientResponse getPatientById(Long patientId) {

        PatientEntity patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found with id: " + patientId));

        return modelMapper.map(patient, PatientResponse.class);
    }

    public List<PatientResponse> getAllPatients() {

        return patientRepository.findAll()
                .stream()
                .map(patient -> modelMapper.map(patient, PatientResponse.class))
                .toList();
    }

    public PatientResponse updatePatient(Long patientId, PatientRequest request) {

        PatientEntity existingPatient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found with id: " + patientId));

        if (!existingPatient.getEmail().equals(request.getEmail())
                && patientRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException(
                    "Email is already registered with another patient");
        }

        if (!existingPatient.getPhoneNumber().equals(request.getPhoneNumber())
                && patientRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new BadRequestException(
                    "Phone number is already registered with another patient");
        }

        modelMapper.map(request, existingPatient);

        PatientEntity updatedPatient = patientRepository.save(existingPatient);

        return modelMapper.map(updatedPatient, PatientResponse.class);
    }

    public void deletePatient(Long patientId) {

        PatientEntity patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found with id: " + patientId));

        patientRepository.delete(patient);
    }
}