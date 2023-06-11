package com.csci3130.trellobackend.banking.controller;

import com.csci3130.trellobackend.banking.entity.BankingModel;
import com.csci3130.trellobackend.banking.service.IBankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/banking")
public class BankingController {

		private final IBankingService iBankingServiceImpl;

		@Autowired
		public BankingController(IBankingService iBankingServiceImpl) {
				this.iBankingServiceImpl = iBankingServiceImpl;
		}

		@PostMapping("/save")
		public BankingModel createBankingInformation(@RequestBody BankingModel bankingModel)
		{
				return iBankingServiceImpl.createBankingInformation(bankingModel);
		}

		@GetMapping("/getBankingInformation")
		public List<BankingModel> getAll()
		{
				return iBankingServiceImpl.getBankingInformation();
		}

}
