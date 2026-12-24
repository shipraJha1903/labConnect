package com.labconnect.doctor.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorResponse {


    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String specialization;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}