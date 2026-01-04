package com.java.medicalapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "doctor")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", nullable = false, length = 50)
    private String name;
    @Column(nullable = false, length = 101)
    private String specialization;
    @Column(nullable = false, length = 100)
    private String email;
    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments;
    @ManyToMany(mappedBy = "doctors")
    private Set<Department> departments = new HashSet<>();
}
