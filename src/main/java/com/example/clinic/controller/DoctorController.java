package com.example.clinic.controller;

import com.example.clinic.dto.DoctorRequest;
import com.example.clinic.model.Doctor;
import com.example.clinic.service.ClinicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private ClinicService service;

    @PostMapping
    public Doctor addDoctor(@RequestBody DoctorRequest request) {
        return service.addDoctor(request);
    }

    @GetMapping
    public List<Doctor> getAll() {
        return service.getAllDoctors();
    }

    @GetMapping("/{id}")
    public Doctor getById(@PathVariable int id) {
        return service.getDoctorById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

}
