package com.practice.spring.ModuleThree;

import com.practice.spring.ModuleThree.entity.Appointment;
import com.practice.spring.ModuleThree.entity.Insurance;
import com.practice.spring.ModuleThree.service.AppointmentService;
import com.practice.spring.ModuleThree.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testAssignInsuranceToPatient(){

        Insurance insurance = Insurance.builder()
                .provider("HDFC")
                .policyNumber("HDFC_123")
                .validUntil(LocalDate.of(2030,10,30))
        .build();

        Insurance result = insuranceService.assignInsuranceToPatient(insurance, 2L);
        System.out.println(result.toString());
    }

 //    @Test
    public void testDeletePatient(){
        insuranceService.deleteInsuranceWhenPatientDeleted(1L);
    }

    //@Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.now())
                .reason("fever")
                .build();

        appointmentService.createNewAppointment(appointment,2l,1l);
    }
}
