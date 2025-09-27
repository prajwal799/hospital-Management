package com.hospitalManagementSystem.hospital_Management_System_Spring_boot.Service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.module.Bills;
import com.hospitalManagementSystem.hospital_Management_System_Spring_boot.repository.BillRepository;

@Service
public class BillService {

	private static final Logger logger = LoggerFactory.getLogger(BillService.class);

	@Autowired
	private BillRepository billRepository;

	public List<Bills> getAllBills() {

		try {
			return billRepository.findAll();
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while fetching all Bills :{}", e.getMessage());
			return null;
		}
	}

	public Bills postBills(@RequestBody Bills bills) {
		try {
			return billRepository.save(bills);
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while creating Bills :{}", e.getMessage());
			return null;
		}
	}

	public Bills getBillById(String id) {
		try {
			return billRepository.findById(id).orElse(null);
		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while fetching the Bills by Id {} :{}", id, e.getMessage());
			return null;
		}
	}

	public void deleteBills(String id) {
		try {
			System.out.println("Fetching the Bills");
			billRepository.deleteById(id);

		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while deleting Bills :{}", e.getMessage());

		}

	}

	public Bills updateBills(String id, @RequestBody Bills bill) {
		try {
			System.out.println("Fetching the Bills");

			Optional<Bills> existingBill = billRepository.findById(id);

			if (existingBill.isPresent()) {
				Bills d = existingBill.get();
				d.setAmount(bill.getAmount());
				// d.setAmount(updatingBill.getAmount());

				d.setStatus(bill.getStatus());
				d.setPatientId(bill.getPatientId());
				return billRepository.save(d);
			} else {
				logger.error("Bill with ID {} not found", id);
				return null;
			}

		} catch (Exception e) {
			System.out.println("Error message" + e.getMessage());
			logger.error("An error occured while updating Bills :{}", e.getMessage());

		}
		return bill;

	}
}
