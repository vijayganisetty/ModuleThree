package com.practice.spring.ModuleThree.service;

import com.practice.spring.ModuleThree.entity.Insurance;
import com.practice.spring.ModuleThree.entity.Patient;
import com.practice.spring.ModuleThree.repository.InsuranceRepository;
import com.practice.spring.ModuleThree.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final  InsuranceRepository insuranceRepository;

    private final PatientRepository patientRepository;


    @Transactional
    public Insurance assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow(
                () -> new RuntimeException("Patient ID not found"));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
        return  insurance;
    }

    @Transactional
    public void updateInsuranceOfPatient(Insurance insurance, Long patientId){

        Patient patient = patientRepository.findById(patientId).orElseThrow(
                () -> new RuntimeException("Patient ID not found"));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
    }

    @Transactional
    public void removeInsuranceOfPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow(
                () -> new RuntimeException("Patient ID not found"));
        patient.setInsurance(null);
    }
}
