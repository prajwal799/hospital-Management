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

import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module.Patient;
import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.repository.PatientRepository;

@Service
public class PatientService {

	private static final Logger logger = LoggerFactory.getLogger(PatientService.class);

	@Autowired
	private PatientRepository patientRepository;

//	public Page<Patient> getAllPatient(int page, int size) {
//		try {
//			Pageable pageable = PageRequest.of(page, size);
//		
//				return patientRepository.findAll(pageable);
//
//		} catch (Exception e) {
//			logger.error("An error occurred while fetching all patients: {}", e.getMessage());
//			return null;
//		}
//	}

	public Page<Patient> getPatientsPaginated(int page, int size) {
		try {
			Pageable pageable = PageRequest.of(page, size);
			return patientRepository.findAll(pageable);
		} catch (Exception e) {
			logger.error("Error fetching paginated patients: {}", e.getMessage());
			return Page.empty();
		}
	}

	public List<Patient> getAllPatients() {
		try {
			return patientRepository.findAll();
		} catch (Exception e) {
			logger.error("Error fetching all patients: {}", e.getMessage());
			return null;
		}
	}


	public Patient createPatient(Patient patient) {
		try {
			return patientRepository.save(patient);
		} catch (Exception e) {
			logger.error("An error occurred while creating the patient: {}", e.getMessage());
			return null;
		}
	}

	public Patient getPatientById(String id) {
		try {
			return patientRepository.findById(id).orElse(null);
		} catch (Exception e) {
			logger.error("An error occurred while fetching patient by ID {}: {}", id, e.getMessage());
			return null;
		}
	}

	public Patient updatePatient(String id, Patient updatedPatient) {
		try {
			Optional<Patient> existingPatient = patientRepository.findById(id);
			if (existingPatient.isPresent()) {
				Patient p = existingPatient.get();
				p.setName(updatedPatient.getName());
				p.setGender(updatedPatient.getGender());
				p.setAge(updatedPatient.getAge());
				return patientRepository.save(p);
			} else {
				logger.error("Patient with ID {} not found", id);
				return null;
			}
		} catch (Exception e) {
			logger.error("An error occurred while updating patient ID {}: {}", id, e.getMessage());
			return null;
		}
	}


	public void deletePatient(String id) {
		try {
			patientRepository.deleteById(id);
		} catch (Exception e) {
			logger.error("An error occurred while deleting the patient with ID {}: {}", id, e.getMessage());
		}
	}
}
