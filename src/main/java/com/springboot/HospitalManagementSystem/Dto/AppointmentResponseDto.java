package com.springboot.HospitalManagementSystem.Dto;

import java.time.LocalDateTime;

public class AppointmentResponseDto {
    private Long id;
    private LocalDateTime appointmentTime;
    private String reason;
    private DoctorResponseDto doctor;
}
