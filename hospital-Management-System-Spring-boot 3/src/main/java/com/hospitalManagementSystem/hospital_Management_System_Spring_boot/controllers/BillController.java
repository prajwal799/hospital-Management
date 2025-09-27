package com.hospitalManagementSystem.hospital_Management_System_Spring_boot.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.Service.BillService;
import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module.Bills;

@RestController
@RequestMapping("/api/v1/bill")
public class BillController {

	@Autowired
	private BillService billService;

	@GetMapping
	public List<Bills> getAllBills() {
		System.out.println("Fetching the Bills");
		return billService.getAllBills();
	}

	@PostMapping
	public ResponseEntity<Bills> postBills(@RequestBody Bills bills) {
		System.out.println("Creating Patient");
		Bills createBill = billService.postBills(bills);
		return ResponseEntity.status(HttpStatus.CREATED).body(createBill);
	}

	@GetMapping("/{id}")
	public Bills getBillById(@PathVariable String id) {
		System.out.println("Fetching data by id");
		return billService.getBillById(id);
	}

	@DeleteMapping("/{id}")
	public void deleteBills(@PathVariable String id) {
		billService.deleteBills(id);

	}

	@PutMapping("/{id}")
	public void updateBills(@PathVariable String id, @RequestBody Bills bill) {
		billService.updateBills(id, bill);
	}

}
