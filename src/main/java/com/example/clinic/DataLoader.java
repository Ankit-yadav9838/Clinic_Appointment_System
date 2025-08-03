package com.example.clinic;

import com.example.clinic.dto.DoctorRequest;
import com.example.clinic.dto.PatientRequest;
import com.example.clinic.service.ClinicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataLoader {

    @Autowired
    private ClinicService service;

    @PostConstruct
    public void loadData() {
        // Add sample doctors
        DoctorRequest doc1 = new DoctorRequest();
        doc1.name = "Dr. Ankit Yadav";
        doc1.specialization = "Cardiologist";
        doc1.availableSlots = Arrays.asList(
                LocalDateTime.now().plusHours(1),
                LocalDateTime.now().plusHours(2));
        service.addDoctor(doc1);

        DoctorRequest doc2 = new DoctorRequest();
        doc2.name = "Dr. Nikhil Pandey";
        doc2.specialization = "Dermatologist";
        doc2.availableSlots = Arrays.asList(
                LocalDateTime.now().plusHours(3),
                LocalDateTime.now().plusHours(4));
        service.addDoctor(doc2);

        // Add sample patients
        PatientRequest pat1 = new PatientRequest();
        pat1.name = "Ravi Verma";
        pat1.age = 30;
        pat1.gender = "Male";
        service.addPatient(pat1);

        PatientRequest pat2 = new PatientRequest();
        pat2.name = "Shreya Singh";
        pat2.age = 25;
        pat2.gender = "Female";
        service.addPatient(pat2);
    }
}
