package com.labconnect.doctor.service;

import com.labconnect.doctor.dto.DoctorRequest;
import com.labconnect.doctor.dto.DoctorResponse;
import com.labconnect.doctor.entity.DoctorEntity;
import com.labconnect.doctor.exception.BadRequestException;
import com.labconnect.doctor.exception.ResourceNotFoundException;
import com.labconnect.doctor.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    public DoctorResponse createDoctor(DoctorRequest request) {

        if (doctorRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Doctor with this email already exists");
        }

        if (doctorRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new BadRequestException("Doctor with this phone number already exists");
        }

        DoctorEntity doctor = modelMapper.map(request, DoctorEntity.class);

        DoctorEntity savedDoctor = doctorRepository.save(doctor);

        return modelMapper.map(savedDoctor, DoctorResponse.class);
    }

    public DoctorResponse getDoctorById(Long doctorId) {

        DoctorEntity doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found with id: " + doctorId));

        return modelMapper.map(doctor, DoctorResponse.class);
    }

    public List<DoctorResponse> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()
                .map(doctor -> modelMapper.map(doctor, DoctorResponse.class))
                .toList();
    }

    public DoctorResponse updateDoctor(Long doctorId, DoctorRequest request) {

        DoctorEntity existingDoctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found with id: " + doctorId));

        if (!existingDoctor.getEmail().equals(request.getEmail())
                && doctorRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already registered with another doctor");
        }

        if (!existingDoctor.getPhoneNumber().equals(request.getPhoneNumber())
                && doctorRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new BadRequestException("Phone number is already registered with another doctor");
        }

        modelMapper.map(request, existingDoctor);

        DoctorEntity updatedDoctor = doctorRepository.save(existingDoctor);

        return modelMapper.map(updatedDoctor, DoctorResponse.class);
    }

    public void deleteDoctor(Long doctorId) {

        DoctorEntity doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found with id: " + doctorId));

        doctorRepository.delete(doctor);
    }
}