package com.springboot.HospitalManagementSystem.Controller;


import com.springboot.HospitalManagementSystem.Dto.AppointmentResponseDto;
import com.springboot.HospitalManagementSystem.Dto.CreateAppointmentRequestDto;
import com.springboot.HospitalManagementSystem.Dto.PatientResponseDto;
import com.springboot.HospitalManagementSystem.Service.AppointmentService;
import com.springboot.HospitalManagementSystem.Service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;;
    private final AppointmentService appointmentService;

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponseDto> createNewAppointment(@RequestBody CreateAppointmentRequestDto createAppointmentRequestDto)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createNewAppointment(createAppointmentRequestDto));
    }

    @GetMapping("/profile")
    private ResponseEntity<PatientResponseDto> getPatientProfile()
    {
        Long patientId=4L;
        return ResponseEntity.ok(patientService.getPatientById(patientId));
    }
}
