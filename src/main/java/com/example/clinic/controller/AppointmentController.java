package com.example.clinic.controller;

import com.example.clinic.dto.AppointmentRequest;
import com.example.clinic.model.Appointment;
import com.example.clinic.service.ClinicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private ClinicService service;

    @PostMapping
    public Appointment book(@RequestBody AppointmentRequest request) {
        return service.bookAppointment(request);
    }

    @GetMapping
    public List<Appointment> getAll() {
        return service.getAllAppointments();
    }

    @GetMapping("/doctor/{doctorId}")
    public List<Appointment> getByDoctor(@PathVariable int doctorId) {
        return service.getAppointmentsByDoctorId(doctorId);
    }
}
