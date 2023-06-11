package com.csci3130.trellobackend.transactions.repository;

import com.csci3130.trellobackend.transactions.entiry.TransactionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionModel, Long> {
}
