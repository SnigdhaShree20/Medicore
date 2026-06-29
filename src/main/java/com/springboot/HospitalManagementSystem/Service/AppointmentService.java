package com.springboot.HospitalManagementSystem.Service;


import com.springboot.HospitalManagementSystem.Dto.AppointmentResponseDto;
import com.springboot.HospitalManagementSystem.Dto.CreateAppointmentRequestDto;
import com.springboot.HospitalManagementSystem.Entity.Appointment;
import com.springboot.HospitalManagementSystem.Entity.Doctor;
import com.springboot.HospitalManagementSystem.Entity.Patient;
import com.springboot.HospitalManagementSystem.Repository.AppointmentRepository;
import com.springboot.HospitalManagementSystem.Repository.DoctorRepository;
import com.springboot.HospitalManagementSystem.Repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class AppointmentService {
    @Autowired
    private  AppointmentRepository appointmentRepository;
    @Autowired
    private  PatientRepository patientRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    private  ModelMapper modelMapper;

    @Transactional
    public AppointmentResponseDto createNewAppointment(CreateAppointmentRequestDto createAppointmentRequestDto) {
        Long doctorId=createAppointmentRequestDto.getDoctorId();
        Long patientId=createAppointmentRequestDto.getPatientId();
        Patient patient=patientRepository.findById(doctorId).orElseThrow(()->new EntityNotFoundException("Patient not found"));
        Doctor doctor=doctorRepository.findById(patientId).orElseThrow(()->new EntityNotFoundException("Doctor not found"));
        Appointment appointment=Appointment.builder()
                .reason(createAppointmentRequestDto.getReason())
                .appointmentTime(createAppointmentRequestDto.getAppointmentTime())
                .build();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        patient.getAppointments().add(appointment);

        appointment=appointmentRepository.save(appointment);
        return modelMapper.map(appointment,AppointmentResponseDto.class);




    }

    @Transactional
    @PreAuthorize("hasAuthority('appointment:write') OR #doctorId == authentication.principal.id")
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId,Long doctorId)
    {
        Appointment appointment =appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();
        appointment.setDoctor(doctor);
        doctor.getAppointments().add(appointment);
        return appointment;
    }
    //we are not using save here because the appointment is in the persistence context and is dirtied

    @PreAuthorize("hasRole('ADMIN') OR (hasRole('DOCTOR') AND #doctorId == authentication.principal.id)")
    public List<AppointmentResponseDto> getAllAppointmentsOfDoctor(Long doctorId)
    {
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();
        return doctor.getAppointments().stream()
                .map(appointment -> modelMapper.map(appointment, AppointmentResponseDto.class))
                .toList();

    }





}
