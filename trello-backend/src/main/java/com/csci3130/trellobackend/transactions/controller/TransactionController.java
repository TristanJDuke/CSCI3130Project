package com.csci3130.trellobackend.transactions.controller;

import com.csci3130.trellobackend.transactions.entiry.TransactionModel;
import com.csci3130.trellobackend.transactions.service.ITransactionService;
import com.csci3130.trellobackend.user.entiry.UserModel;
import com.csci3130.trellobackend.user.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transaction")
public class TransactionController
{
    private final ITransactionService transactionService;

    @Autowired
    public TransactionController(IUserService userServiceImpl, ITransactionService transactionService){
        this.transactionService = transactionService;
    }

    @PostMapping("/save")
    public TransactionModel addTransaction(@RequestBody TransactionModel transactionModel) throws Exception {
        return transactionService.createTransaction(transactionModel);
    }

    @GetMapping("/getAll")
    public List<TransactionModel> getAllUsers()
    {
        return transactionService.getAllTransactions();
    }
}
