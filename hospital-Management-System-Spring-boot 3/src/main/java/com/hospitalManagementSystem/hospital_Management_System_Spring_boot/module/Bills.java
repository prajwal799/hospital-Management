package com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Id;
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
public class Bills {

	@Id

	private String id;
	private String patientId;
	private double amount;
	private String status;

	public String getId() {
		return id;
	}

	public String getPatientId() {
		return patientId;
	}

	public double getAmount() {
		return amount;
	}

	public String getStatus() {
		return status;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@JsonCreator
	public Bills(@JsonProperty("id") String id, @JsonProperty("patientId") String patientId,
			@JsonProperty("amount") double amount, @JsonProperty("status") String status) {

		this.id = id;
		this.patientId = patientId;
		this.amount = amount;
		this.status = status;

	}

}
