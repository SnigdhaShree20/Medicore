package com.springboot.HospitalManagementSystem.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.*;


@Entity
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToOne//can be seen only in the owning side because  we have not created a relation in the other side as well
    private Doctor headDoctor;//in this scenario this is owned by Department and the head doctor data cannot be seen in the Doctor table .

    @ManyToMany
    @JoinTable(name="Department_doctors",
    joinColumns = @JoinColumn(name="dpt_id"),
    inverseJoinColumns = @JoinColumn(name="doctor_id"))
    private Set<Doctor> doctors = new HashSet<>();
}
