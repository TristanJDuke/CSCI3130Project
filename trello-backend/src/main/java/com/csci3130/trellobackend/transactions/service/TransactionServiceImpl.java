package com.csci3130.trellobackend.transactions.service;

import com.csci3130.trellobackend.transactions.entiry.TransactionModel;
import com.csci3130.trellobackend.transactions.repository.TransactionRepository;
import com.csci3130.trellobackend.user.entiry.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionServiceImpl implements ITransactionService{

    private final TransactionRepository transactionRepository;


    @Autowired
    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository=transactionRepository;
    }

    @Override
    public TransactionModel createTransaction(TransactionModel transactionModel) {
        return transactionRepository.save(transactionModel);
    }

    @Override
    public TransactionModel findTransactionById(Long transactionId)
    {
        TransactionModel transactionModel = null;

        Optional<TransactionModel> optionalTaskModel=  transactionRepository.findById(transactionId);
        if(optionalTaskModel.isPresent())
        {
            transactionModel=optionalTaskModel.get();
        }

        return transactionModel;
    }

    @Override
    public List<TransactionModel> getAllTransactions()
    {
        return transactionRepository.findAll();
    }
}
