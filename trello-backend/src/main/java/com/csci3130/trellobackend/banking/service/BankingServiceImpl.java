package com.csci3130.trellobackend.banking.service;

import com.csci3130.trellobackend.banking.entity.BankingModel;
import com.csci3130.trellobackend.banking.repository.BankingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BankingServiceImpl implements IBankingService {

		BankingRepository bankingRepository;

		@Autowired
		public BankingServiceImpl(BankingRepository bankingRepository) {
				this.bankingRepository = bankingRepository;
		}

		@Override
		public BankingModel createBankingInformation(BankingModel bankingModel) {
				return bankingRepository.save(bankingModel);
		}

		@Override
		public BankingModel findById(long bankingId){
			Optional<BankingModel> bankingModel = bankingRepository.findById(bankingId);
			return bankingModel.orElse(null);
		}

		@Override
		public List<BankingModel> getBankingInformation() {
				return bankingRepository.findAll();
		}
}
