package com.practice.spring.ModuleThree.repository;

import com.practice.spring.ModuleThree.dto.CPatientInfo;
import com.practice.spring.ModuleThree.dto.IPatientInfo;
import com.practice.spring.ModuleThree.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {

    //read only
    @Query( "select p.id as id, p.name as name, p.email as email from Patient p")
    List<IPatientInfo>  getAllPatientInfo();

    @Query("select new com.practice.spring.ModuleThree.dto.CPatientInfo(p.id, p.name) " + " from Patient p")
    List<CPatientInfo> getAllPatientInfoClass();

    @Modifying
    @Transactional
    @Query("Update Patient p set p.name = :name where p.id = :id")
    int updatePatientNameWithId(@Param("name") String name, @Param("id") long id);
}
