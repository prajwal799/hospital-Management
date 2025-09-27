package com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

// MongoDB collection name
@Document(collection = "patient")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Patient {

	@Id
	private String id; // Let MongoDB generate ObjectId

	private String name;
	private String gender;
	private int age;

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

	@JsonCreator
	public Patient(@JsonProperty("id") String id, @JsonProperty("name") String name,
			@JsonProperty("gender") String gender, @JsonProperty("age") int age) {
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.age = age;
	}
}
