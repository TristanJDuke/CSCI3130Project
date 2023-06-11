package com.csci3130.trellobackend.transactions.service;

import com.csci3130.trellobackend.banking.entity.BankingModel;
import com.csci3130.trellobackend.transactions.entiry.TransactionModel;
import com.csci3130.trellobackend.user.entiry.UserModel;

import java.util.List;

public interface ITransactionService {
	 TransactionModel createTransaction(TransactionModel transactionModel);

	List<TransactionModel> getAllTransactions();

	TransactionModel findTransactionById(Long transactionId);
}
