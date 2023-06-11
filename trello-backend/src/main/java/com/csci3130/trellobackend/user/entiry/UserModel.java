package com.csci3130.trellobackend.user.entiry;

import com.csci3130.trellobackend.banking.entity.BankingModel;
import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.transactions.entiry.TransactionModel;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class UserModel
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long User_ID;

    private String First_name;

    private String Last_name;

    private String email;


    private String password;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "Task_ID", referencedColumnName = "id")
    List<TaskModel> Task;

    @OneToOne(targetEntity = BankingModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "bankingmodel_id", referencedColumnName = "id")
    private BankingModel bankingModel;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "transaction_id", referencedColumnName = "id")
    List <TransactionModel> transactions;







    //All args constructor
    public UserModel(Long user_ID, String first_name, String last_name, String email, Long membership_ID, String password, List<TaskModel> tasks, BankingModel bankingModel, List<TransactionModel> transactions) {
        User_ID = user_ID;
        First_name = first_name;
        Last_name = last_name;
        this.email = email;
        this.password = password;
        this.bankingModel = bankingModel;
        this.transactions = transactions;
    }


    //No args constructor
    public UserModel() {

    }








    public Long getUser_ID() {
        return User_ID;
    }

    public void setUser_ID(Long user_ID) {
        User_ID = user_ID;
    }

    public String getFirst_name() {
        return First_name;
    }

    public void setFirst_name(String first_name) {
        First_name = first_name;
    }

    public String getLast_name() {
        return Last_name;
    }

    public void setLast_name(String last_name) {
        Last_name = last_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public BankingModel getBankingModel() {
        return bankingModel;
    }

    public void setBankingModel(BankingModel bankingModel) {
        this.bankingModel = bankingModel;
    }

    public List<TransactionModel> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<TransactionModel> transactions) {
        this.transactions = transactions;
    }
}
