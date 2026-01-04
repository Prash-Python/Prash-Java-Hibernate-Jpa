package com.java.medicalapp.repository;

import com.java.medicalapp.dto.BloodGroupResponse;
import com.java.medicalapp.entity.Patient;
import com.java.medicalapp.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
//    The below 5 are query methods that are aided by the JpaRepository.
    Patient findByName(String name);
    Patient findByEmail(String email);
    Optional<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);
    List<Patient> findAllByGenderIs(String gender);
    List<Patient> findByNameContainingOrderByIdDesc(String name);

//    The below 3 is custom query in Hibernate sql.
    @Query("select p from Patient p where p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("Select p from Patient p where p.birthDate > :birthDate")
    List<Patient> findPatientsByBornAfterDate(@Param("birthDate") LocalDate birthDate);

    @Query("SELECT p.bloodGroup, COUNT(p) from Patient p group by p.bloodGroup")
    List<Object[]> findByBloodGroupType();

//    This is called projection. Here we can bring one or more data specifically instead of entire Patient class data.
//    This is possible only with Hibernate Sql where @nativeQuery is false. It cannot be used with sql queries.
    @Query("SELECT new com.java.medicalapp.dto.BloodGroupResponse(p.bloodGroup, COUNT(p)) from Patient p group by p.bloodGroup")
    List<BloodGroupResponse> findByBloodGroupTypes();

    @Modifying
    @Transactional
    @Query("UPDATE Patient p SET p.name = :name where p.id = :id")
    int updateNameForPatient(@Param("name") String name, @Param("id") Long id);

    @Query("Select p from Patient p")
    Page<Patient> findAllPatientsInfo(Pageable pageable);

//    The below is native sql query that is similar to how we write actual sql in native databases like Postgres sql.
    @Query(value = "select * from patient", nativeQuery = true)
    List<Patient> findAllPatients();

    @Query("Select p from Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
    List<Patient> findAllPatientsWithAppointmentsAndDoctors();
}
