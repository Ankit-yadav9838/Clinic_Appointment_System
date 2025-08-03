package com.example.clinic.repository;

import com.example.clinic.model.*;
import java.util.*;

import org.springframework.stereotype.Repository;

public class ClinicRepository {
    public Map<Integer, Doctor> doctorMap = new HashMap<>();
    public Map<Integer, Patient> patientMap = new HashMap<>();
    public Map<Integer, Appointment> appointmentMap = new HashMap<>();
}
