package com.java.medicalapp;

import com.java.medicalapp.entity.Appointment;
import com.java.medicalapp.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;


@SpringBootTest
public class AppointmentTests {
    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void createNewAppointment(){
        Appointment appointment = Appointment
                .builder()
                .appointmentTime(LocalDateTime.of(2026, 1, 31, 17, 30, 0))
                .reason("Cold")
                .build();
        var newAppointment = appointmentService.makeAppointment(appointment, 2L, 1L);
        System.out.println(newAppointment);
        var updatedAppointment = appointmentService.reAssignDoctorAppointment(newAppointment.getId(),  2L);
        System.out.println(updatedAppointment);
    }
}
