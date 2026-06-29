package com.springboot.HospitalManagementSystem.Dto;

import com.springboot.HospitalManagementSystem.Entity.type.BloodGrouptype;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientResponseDto {
    private Long patientId;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private BloodGrouptype bloodGroupType;
}
