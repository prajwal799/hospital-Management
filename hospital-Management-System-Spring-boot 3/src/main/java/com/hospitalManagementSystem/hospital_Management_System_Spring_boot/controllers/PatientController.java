package com.hospitalManagementSystem.hospital_Management_System_Spring_boot.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.Service.PatientService;
import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module.Patient;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

	@Autowired
	private PatientService patientService;

	@GetMapping
	public Page<Patient> getAllPatients(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "0") int size) {
		if(size > 0) {
			return patientService.getPatientsPaginated(page, size);
		}
		else {
			List<Patient> allPatients = patientService.getAllPatients();
			return new PageImpl<>(allPatients);
		}
	}

	@PostMapping
	public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
		System.out.println("Creating Patient: " + patient.toString() + "Data");
		Patient createdPatient = patientService.createPatient(patient);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdPatient);
	}

	@GetMapping("/{id}")
	public Patient getPatientById(@PathVariable String id) {

		return patientService.getPatientById(id);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deletePatient(@PathVariable String id) {
		patientService.deletePatient(id);
	}

	@PutMapping("/{id}")
	public Patient updatePatient(@PathVariable String id, @RequestBody Patient patient) {
		return patientService.updatePatient(id, patient);
	}
}
