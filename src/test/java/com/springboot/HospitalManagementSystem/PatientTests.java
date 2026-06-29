package com.springboot.HospitalManagementSystem;

import com.springboot.HospitalManagementSystem.Entity.Patient;
import com.springboot.HospitalManagementSystem.Repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void  testPatientRepository(){
        List<Patient> patients= patientRepository.findAll();//select * from patients;
        System.out.println(patients);
    }
}
