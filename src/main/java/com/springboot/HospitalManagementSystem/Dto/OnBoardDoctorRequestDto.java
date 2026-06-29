package com.springboot.HospitalManagementSystem.Dto;

import lombok.Data;

@Data
public class OnBoardDoctorRequestDto {

    private Long userId;
    private String specialization;
    private String name;
}
