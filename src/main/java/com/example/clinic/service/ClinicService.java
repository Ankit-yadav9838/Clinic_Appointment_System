package com.example.clinic.service;

import com.example.clinic.dto.*;
import com.example.clinic.model.*;
import com.example.clinic.repository.ClinicRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class ClinicService {

    private final ClinicRepository repo = new ClinicRepository();
    private final AtomicInteger doctorIdGen = new AtomicInteger(1);
    private final AtomicInteger patientIdGen = new AtomicInteger(1);
    private final AtomicInteger appointmentIdGen = new AtomicInteger(1);

    public Doctor addDoctor(DoctorRequest request) {
        int id = doctorIdGen.getAndIncrement();

        // Convert List<String> → List<LocalDateTime>
        List<LocalDateTime> slots = request.availableSlots != null ? request.availableSlots : new ArrayList<>();
        Doctor d = new Doctor(id, request.name, request.specialization, slots);
        repo.doctorMap.put(id, d);
        return d;
    }

    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(repo.doctorMap.values());
    }

    public Optional<Doctor> getDoctorById(int id) {
        return Optional.ofNullable(repo.doctorMap.get(id));
    }

    public Patient addPatient(PatientRequest request) {
        int id = patientIdGen.getAndIncrement();
        Patient p = new Patient(id, request.name, request.age, request.gender);
        repo.patientMap.put(id, p);
        return p;
    }

    public List<Patient> getAllPatients() {
        return new ArrayList<>(repo.patientMap.values());
    }

    public Appointment bookAppointment(AppointmentRequest request) {
        Doctor doc = repo.doctorMap.get(request.doctorId);
        Patient pat = repo.patientMap.get(request.patientId);

        if (doc == null || pat == null)
            throw new RuntimeException("Invalid doctor or patient ID");

        // Check slot
        System.out.println("Doctor Slots: " + doc.getAvailableSlots());
        System.out.println("Requested Slot: " + request.slot);

        if (!doc.getAvailableSlots().contains(request.slot)) {
            throw new RuntimeException("Slot not available");
        }

        // Check if slot is already booked
        boolean alreadyBooked = repo.appointmentMap.values().stream()
                .anyMatch(a -> a.getDoctorId() == request.doctorId && a.getSlot().equals(request.slot));

        if (alreadyBooked)
            throw new RuntimeException("Slot already booked");

        int id = appointmentIdGen.getAndIncrement();
        Appointment appt = new Appointment(id, request.doctorId, request.patientId, request.slot);
        repo.appointmentMap.put(id, appt);
        return appt;
    }

    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(repo.appointmentMap.values());
    }

    public List<Appointment> getAppointmentsByDoctorId(int doctorId) {
        return repo.appointmentMap.values().stream()
                .filter(a -> a.getDoctorId() == doctorId)
                .collect(Collectors.toList());
    }
}
