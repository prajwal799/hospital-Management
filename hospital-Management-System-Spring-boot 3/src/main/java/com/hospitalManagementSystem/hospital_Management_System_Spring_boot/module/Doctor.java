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
public class Doctor {

	@Id
	private String id;
	private String name;
	private String gender;
	private int age;
	private String specialization;

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getGender() {
		return gender;
	}

	public int getAge() {
		return age;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	@JsonCreator
	public Doctor(@JsonProperty("id") String id, @JsonProperty("name") String name,
			@JsonProperty("gender") String gender, @JsonProperty("age") int age,
			@JsonProperty("specialization") String specialization) {
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.age = age;
		this.specialization = specialization;
	}

}
