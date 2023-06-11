package com.csci3130.trellobackend.banking.repository;

import com.csci3130.trellobackend.banking.entity.BankingModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankingRepository extends JpaRepository<BankingModel, Long> {
}

