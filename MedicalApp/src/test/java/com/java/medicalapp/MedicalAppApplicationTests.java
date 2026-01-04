package com.java.medicalapp;

import com.java.medicalapp.dto.BloodGroupResponse;
import com.java.medicalapp.entity.Patient;
import com.java.medicalapp.entity.type.BloodGroupType;
import com.java.medicalapp.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
class MedicalAppApplicationTests {
    @Autowired
    private PatientRepository patientRepository;

    @Test
    void contextLoads() {
        Patient patientByName = patientRepository.findByName("Joseph");
        System.out.println("Patient Name: " + patientByName);
        Patient patientByEmail = patientRepository.findByEmail("diya@example.com");
        System.out.println("Patient Email: " + patientByEmail);
        List<Patient> femalePatients = patientRepository.findAllByGenderIs("Female");
        for (Patient patient : femalePatients){
            System.out.println(patient);
        }
        List<Patient> patientContainingName = patientRepository.findByNameContainingOrderByIdDesc("Di");
        for (Patient patient : patientContainingName){
            System.out.println(patient);
        }
        List<Patient> allPatients = patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);
        for (Patient patient : allPatients){
            System.out.println(patient);
        }

        List<Patient> specificPatients = patientRepository.findPatientsByBornAfterDate(LocalDate.of(1986,5, 5));
        for (Patient patient : specificPatients){
            System.out.println(patient);
        }

        List<Object[]> patientsCountByBloodGroup = patientRepository.findByBloodGroupType();
        for (Object[] objects : patientsCountByBloodGroup){
            System.out.println(objects[0] + ": " + objects[1]);
        }

        List<Patient> allPatientsList = patientRepository.findAllPatients();
        for (Patient patient : allPatientsList){
            System.out.println(patient);
        }

        int updatedNameRowsCount = patientRepository.updateNameForPatient("Diyaa", 2L);
        System.out.println(updatedNameRowsCount);

        List<BloodGroupResponse> bloodGroupResponses = patientRepository.findByBloodGroupTypes();
        for (BloodGroupResponse bloodGroupResponse : bloodGroupResponses){
            System.out.println(bloodGroupResponse);
        }

        Page<Patient> allThePatients = patientRepository.findAllPatientsInfo(PageRequest.of(0, 2, Sort.by("name")));
        for (Patient patient : allThePatients){
            System.out.println(patient);
        }

    }

}
