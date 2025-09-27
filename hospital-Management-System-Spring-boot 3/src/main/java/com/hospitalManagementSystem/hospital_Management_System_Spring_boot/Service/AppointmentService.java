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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module.Appointment;
import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.repository.AppointmentRepository;

@Service
public class AppointmentService {
	private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

	@Autowired
	private AppointmentRepository appointmentRepository;

	public List<Appointment> getAllAppointments() {

		try {
			return appointmentRepository.findAll();
		} catch (Exception e) {
			logger.error("An error occured while fetching all appointment :{}", e.getMessage());
			return null;
		}
	}

	public Page<Appointment> getAllAppointmentPagination(int page, int size) {
		try {
			Pageable pageable = PageRequest.of(page, size);
			return appointmentRepository.findAll(pageable);
		} catch (Exception e) {
			logger.error("An error occured while fetching all appointment :{}", e.getMessage());
			return null;
		}
	}

	public Appointment createAppointments(@RequestBody Appointment appointment) {
		try {

			return appointmentRepository.save(appointment);
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while creating the appointment :{}", e.getMessage());
			return null;
		}
	}

	public Appointment getAppointmentById(String id) {
		try {

			return appointmentRepository.findById(id).orElse(null);
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while fetching the appointment by ID {} :{}", id, e.getMessage());
			return null;
		}
	}

	public void deleteAppointment(String id) {
		try {
			System.out.println("Service layel");
			appointmentRepository.deleteById(id);
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while deleting the appointment :{}", e.getMessage());
		}

	}

	public Appointment updateAppointment(@PathVariable String id, @RequestBody Appointment appointment) {
		try {
			Optional<Appointment> existingAppointment = appointmentRepository.findById(id);
			if (existingAppointment.isPresent()) {
				Appointment b = existingAppointment.get();
				b.setDate(appointment.getDate());
				b.setDoctorId(appointment.getDoctorId());
				b.setPatiendId(appointment.getPatiendId());
				return appointmentRepository.save(b);

			} else {
				logger.error("Doctor with ID {} not found", id);
				return null;
			}
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while updating the appointment :{}", e.getMessage());
		}
		return null;

	}

}
