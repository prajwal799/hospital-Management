package com.hospitalManagementSystem.hospital_Management_System_Spring_boot.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
//import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module.Patient;

@Repository
public interface PatientRepository extends MongoRepository<Patient, String> {

}
