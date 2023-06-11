package com.csci3130.trellobackend.banking.service;

import com.csci3130.trellobackend.banking.entity.BankingModel;

import java.util.List;

public interface IBankingService {

		BankingModel createBankingInformation(BankingModel bankingModel);

		List<BankingModel> getBankingInformation();

		BankingModel findById(long bankingId);
}
