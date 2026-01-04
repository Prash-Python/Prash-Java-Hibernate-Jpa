package com.java.medicalapp;

import com.java.medicalapp.entity.Insurance;
import com.java.medicalapp.entity.Patient;
import com.java.medicalapp.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class PatientInsuranceTests {
    @Autowired
    private InsuranceService insuranceService;
    @Test
    public void testPatientInsurance(){
        Insurance insurance = Insurance
                .builder()
                .policyNumber("SBI_12345")
                .provider("SBI")
                .validUntil(LocalDate.of(2050, 12, 31))
                .build();
        Patient patient = insuranceService.assignInsuranceToPatient(1L, insurance);
        System.out.println(patient);
        var newPatient = insuranceService.removeInsuranceFromPatient(patient.getId());
        System.out.println(newPatient);
    }
}
