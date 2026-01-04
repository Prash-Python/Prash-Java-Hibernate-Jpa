package com.java.medicalapp.service;

import com.java.medicalapp.entity.Appointment;
import com.java.medicalapp.entity.Doctor;
import com.java.medicalapp.entity.Patient;
import com.java.medicalapp.repository.AppointmentRepository;
import com.java.medicalapp.repository.DoctorRepository;
import com.java.medicalapp.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    @Transactional
    public Appointment makeAppointment(Appointment appointment, Long patientId, Long doctorId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        doctor.getAppointments().add(appointment);
        patient.getAppointments().add(appointment);
        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignDoctorAppointment(Long appointmentId, Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        appointment.setDoctor(doctor);
        doctor.getAppointments().add(appointment);
        return appointment;
    }
}
