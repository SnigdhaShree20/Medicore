package com.springboot.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(length=550)
    private String reason;


  @ManyToOne//we dont want patient to be created when an appointment is created hence we are not doing cascading at all.
  @JoinColumn(name="patient_id",nullable = false)//patient is required for every appointment
  private Patient patient;

  @ManyToOne
  @JoinColumn(name="doctor_id",nullable = false)//doctor is also required for every appointment.
  private Doctor doctor;

}
