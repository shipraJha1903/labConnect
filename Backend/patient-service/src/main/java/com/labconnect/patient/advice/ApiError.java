package com.labconnect.patient.advice;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiError {

    private boolean success;
    private String message;
    private String errorCode;
    private String path;
    private LocalDateTime timestamp;
}