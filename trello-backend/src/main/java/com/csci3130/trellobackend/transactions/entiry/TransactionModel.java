package com.csci3130.trellobackend.transactions.entiry;

import com.csci3130.trellobackend.banking.entity.BankingModel;
import com.csci3130.trellobackend.task.model.TaskModel;

import javax.persistence.*;
import java.util.List;

@Entity
public class TransactionModel
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String receiverName;

    private String receivedTime;

    private long amount;

    public TransactionModel(String receiverName, String receivedTime, long amount) {
        this.receiverName = receiverName;
        this.receivedTime = receivedTime;
        this.amount = amount;
    }

    public TransactionModel() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getReceivedTime() {
        return receivedTime;
    }

    public void setReceivedTime(String receivedTime) {
        this.receivedTime = receivedTime;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }
}
