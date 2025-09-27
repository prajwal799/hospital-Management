package com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Appointment {
	@Id

	private String id;

	@ManyToOne
	private String patientid;
	private String doctorId;
	private String date;

	public String getId() {
		return id;
	}

	public String getPatiendId() {
		return patientid;
	}

	public String getDoctorId() {
		return doctorId;
	}

	public String getDate() {
		return date;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setPatiendId(String patientid) {
		this.patientid = patientid;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public void setDate(String date) {
		this.date = date;
	}

	@JsonCreator
	public Appointment(@JsonProperty("id") String id, @JsonProperty("patientid") String patientid,
			@JsonProperty("doctorId") String doctorId, @JsonProperty("date") String date) {

		this.id = id;
		this.patientid = patientid;
		this.doctorId = doctorId;
		this.date = date;

	}

}
