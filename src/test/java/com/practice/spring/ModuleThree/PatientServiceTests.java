package com.practice.spring.ModuleThree;


import com.practice.spring.ModuleThree.dto.CPatientInfo;
import com.practice.spring.ModuleThree.dto.IPatientInfo;
import com.practice.spring.ModuleThree.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTests {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatient(){
      List<IPatientInfo> patientList = patientRepository.getAllPatientInfo();

      List<CPatientInfo> patientInfoList = patientRepository.getAllPatientInfoClass();

//      for(IPatientInfo p : patientList){
//          System.out.println(p.getId()+" "+ p.getName()+ " "+ p.getEmail());
//      }

        for(CPatientInfo p : patientInfoList ){
            System.out.println(p);
        }
    }

    @Test
    public void testModifyPatient(){

        int rowsEffected = patientRepository.updatePatientNameWithId("vijay", 1L);
        System.out.println("rows effected : "+ rowsEffected);
    }
}
