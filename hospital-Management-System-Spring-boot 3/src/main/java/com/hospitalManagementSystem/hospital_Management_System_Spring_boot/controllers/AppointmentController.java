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

import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.Service.AppointmentService;
import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module.Appointment;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

	@Autowired
	private AppointmentService appointmentService;

//	@Autowired
//	private WebhookService webhookService;

	@GetMapping
	public Page<Appointment> getAllAppointments(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "0") int size) {

		if (size > 0) {
			return appointmentService.getAllAppointmentPagination(page, size);
		} else {
			List<Appointment> appointment = appointmentService.getAllAppointments();
			return new PageImpl<>(appointment);
		}
	}

	@PostMapping
	public ResponseEntity<Appointment> createAppointments(@RequestBody Appointment appointment) {

		Appointment createAppointment = appointmentService.createAppointments(appointment);
//		Map<String, Object> payload = new HashMap<>();
//		payload.put("appointmentId", createAppointment.getId());
//		payload.put("patientId", createAppointment.getPatiendId());
//		payload.put("doctorId", createAppointment.getDoctorId());
//		payload.put("appointmentDate", createAppointment.getDate());
//
//		String webhookUrl = "http://localhost:80808/webhook";
//		webhookService.sendWebhook(webhookUrl, payload);

		// return createAppointment;
		return ResponseEntity.status(HttpStatus.CREATED).body(createAppointment);
	}

	@GetMapping("/{id}")
	public Appointment getAppointmentById(@PathVariable String id) {

		return appointmentService.getAppointmentById(id);
	}

	@DeleteMapping("/{id}")
	public void deleteAppointment(@PathVariable String id) {
		appointmentService.deleteAppointment(id);
	}

	@PutMapping("/{id}")
	public void updateAppointment(@PathVariable String id, @RequestBody Appointment appointment) {
		appointmentService.updateAppointment(id, appointment);
	}

}
