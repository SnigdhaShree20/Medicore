package com.springboot.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.*;


@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String specialization;
    @Column(unique = true)
    private String email;

    @ManyToMany(mappedBy = "doctors")
     private Set<Department> departments = new HashSet<>();

    @OneToOne
    @MapsId
    private User user;

     @OneToMany(mappedBy="doctor")
     private List<Appointment> appointments= new ArrayList<>();
}
