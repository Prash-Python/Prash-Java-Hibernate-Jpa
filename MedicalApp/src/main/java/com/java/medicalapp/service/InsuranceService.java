package com.java.medicalapp.service;

import com.java.medicalapp.entity.Insurance;
import com.java.medicalapp.entity.Patient;
import com.java.medicalapp.repository.InsuranceRepository;
import com.java.medicalapp.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    @Autowired
    private final PatientRepository patientRepository;
    @Autowired
    private final InsuranceRepository insuranceRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Long patientId, Insurance insurance){
        Patient patient = patientRepository.findById(patientId).orElseThrow(
                ()-> new EntityNotFoundException("Patient not found")
        );
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
        return patient;
    }

    @Transactional
    public Patient removeInsuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
        return patient;
    }
}
