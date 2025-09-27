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
import org.springframework.web.bind.annotation.RestController;

import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.Service.DoctorService;
import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module.Doctor;

@RestController
@RequestMapping("/api/v1/doctor")
public class DoctorController {

	@Autowired
	private DoctorService doctorService;

	@GetMapping
	public Page<Doctor> getAllDoctors(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "0") int size) {

		System.out.println(page + size + "$$$$$");
		if (size > 0) {

			return doctorService.getAllDoctorPagination(page, size);

		} else {
			List<Doctor> allDoctor = doctorService.getAllDoctors();
			return new PageImpl<>(allDoctor);
		}
	}

	@PostMapping
	public ResponseEntity<Doctor> createDoctors(@RequestBody Doctor doctor) {
		System.out.println("Creating Doctor");
		Doctor createdDoctor = doctorService.createDoctors(doctor);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdDoctor);
	}

	@GetMapping("/{id}")
	public Doctor getDoctorById(@PathVariable String id) {
		System.out.println("Fetching data by id");
		return doctorService.getDoctorById(id);
	}

	@DeleteMapping("/{id}")
	public void deleteDoctor(@PathVariable String id) {
		doctorService.deleteDoctor(id);

	}

	@PutMapping("/{id}")
	public void updateDoctor(@PathVariable String id, @RequestBody Doctor doctor) {
		doctorService.updateDoctor(id, doctor);
	}

}
