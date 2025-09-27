package com.hospitalManagementSystem.hospital_Management_System_Spring_boot.Service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module.Doctor;
import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.repository.DoctorRepository;

@Service
public class DoctorService {

	private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

	@Autowired
	private DoctorRepository doctorRepository;

	public List<Doctor> getAllDoctors() {
		try {
			return doctorRepository.findAll();
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while fetching all Doctor :{}", e.getMessage());
			return null;
		}

	}

	public Page<Doctor> getAllDoctorPagination(int page, int size) {
		try {
			Pageable pageable = PageRequest.of(page, size);
			return doctorRepository.findAll(pageable);

		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while fetching all Doctor :{}", e.getMessage());
			return null;
		}

	}

	public Doctor createDoctors(Doctor doctor) {
		try {
			return doctorRepository.save(doctor);
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while creating the Doctor :{}", e.getMessage());
			return null;
		}
	}

	public Doctor getDoctorById(String id) {
		try {
			return doctorRepository.findById(id).orElse(null);
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while fetching Doctor by ID {} :{}", id, e.getMessage());
			return null;
		}
	}

	public void deleteDoctor(String id) {
		try {
			doctorRepository.deleteById(id);
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while deleting  Doctor :{}", e.getMessage());

		}

	}

	public Doctor updateDoctor(String id, Doctor updateDoctor) {
		try {
			Optional<Doctor> existingDoctor = doctorRepository.findById(id);

			if (existingDoctor.isPresent()) {
				Doctor d = existingDoctor.get();
				d.setName(updateDoctor.getName());
				d.setAge(updateDoctor.getAge());
				d.setGender(updateDoctor.getGender());
				d.setSpecialization(updateDoctor.getSpecialization());
				return doctorRepository.save(d);
			} else {
				logger.error("Doctor with ID {} not found", id);
				return null;
			}

		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while updating doctor :{}", e.getMessage());
			return null;
		}

	}

}
