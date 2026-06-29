package com.springboot.HospitalManagementSystem.Service;

import com.springboot.HospitalManagementSystem.Entity.Insurance;
import com.springboot.HospitalManagementSystem.Entity.Patient;
import com.springboot.HospitalManagementSystem.Repository.InsuranceRepository;
import com.springboot.HospitalManagementSystem.Repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    @Autowired
    private InsuranceRepository insuranceRepository;
    @Autowired
    private PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){

        Patient patient = patientRepository.findById(patientId).orElseThrow(()->new EntityNotFoundException("Patient not found with id"+patientId));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);//maintenance of bidirectional consistency.

      return patient;
    }

    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patientId)
    {
        Patient patient= patientRepository.findById(patientId).orElseThrow(()->new EntityNotFoundException("Patient not found with id"+patientId));
        patient.setInsurance(null);
        return patient;
    }

}
