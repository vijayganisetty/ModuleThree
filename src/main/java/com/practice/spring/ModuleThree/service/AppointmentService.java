package com.practice.spring.ModuleThree.service;

import com.practice.spring.ModuleThree.entity.Appointment;
import com.practice.spring.ModuleThree.entity.Doctor;
import com.practice.spring.ModuleThree.entity.Patient;
import com.practice.spring.ModuleThree.repository.AppointmentRepository;
import com.practice.spring.ModuleThree.repository.DoctorRepository;
import com.practice.spring.ModuleThree.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private  final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;


    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long patientId, Long doctorID){

        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorID).orElseThrow();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        return appointmentRepository.save(appointment);
    }


}
