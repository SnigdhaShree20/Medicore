package com.springboot.HospitalManagementSystem.Entity;

import com.springboot.HospitalManagementSystem.Entity.type.BloodGrouptype;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@ToString
@Getter
@Setter
@Table(name ="patient",
//uniqueConstraints={@UniqueConstraint(name="unique_patient_email",columnNames={"email"})},
indexes={@Index(name="idx_patient_birth_date",columnList = "birthDate")})

@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Patient  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @Column(nullable=false)
    private String name;
    private LocalDate birthDate;
    @Column(unique=true,nullable=false)
    private String email;
    private String gender;


    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGrouptype bloodGroup;

    @OneToOne(cascade=CascadeType.ALL,orphanRemoval=true)
    @JoinColumn(name="patient_insurance_id")//this is mentioned in the owning side.Patient may or may not have insurance but an Insurance will always have a Patient
    private Insurance insurance;

    @OneToOne
    @MapsId
    private User user;

    @OneToMany(mappedBy="patient",cascade={CascadeType.REMOVE},orphanRemoval=true,fetch=FetchType.EAGER)
    private List<Appointment> appointments= new ArrayList<>();//because one patient can have multiple appointments
    //if one patient is deleted all his appointments will also get deleted which is done by cascade={CascadeType.REMOVE}
    //if an appointment in the patient is made null (orphan) that automatically gets removed from appointment
}
