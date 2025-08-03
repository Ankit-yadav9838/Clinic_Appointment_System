package com.example.clinic.dto;

import java.time.LocalDateTime;

public class AppointmentRequest {
    public int doctorId;
    public int patientId;
    public LocalDateTime slot;
}
