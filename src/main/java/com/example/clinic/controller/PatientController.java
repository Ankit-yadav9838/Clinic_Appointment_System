package com.example.clinic.controller;

import com.example.clinic.dto.PatientRequest;
import com.example.clinic.model.Patient;
import com.example.clinic.service.ClinicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private ClinicService service;

    @PostMapping
    public Patient addPatient(@RequestBody PatientRequest request) {
        return service.addPatient(request);
    }

    @GetMapping
    public List<Patient> getAll() {
        return service.getAllPatients();
    }
}
