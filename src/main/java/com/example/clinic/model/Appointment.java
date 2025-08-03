package com.example.clinic.model;

import java.time.LocalDateTime;

public class Appointment {
    private int id;
    private int doctorId;
    private int patientId;
    private LocalDateTime slot;

    public Appointment() {
    }

    public Appointment(int id, int doctorId, int patientId, LocalDateTime slot) {
        this.id = id;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.slot = slot;
    }

    public int getId() {
        return id;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public int getPatientId() {
        return patientId;
    }

    public LocalDateTime getSlot() {
        return slot;
    }
}
