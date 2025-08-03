package com.example.clinic.dto;

import java.time.LocalDateTime;
import java.util.List;

public class DoctorRequest {
    public String name;
    public String specialization;
    public List<LocalDateTime> availableSlots;
}
