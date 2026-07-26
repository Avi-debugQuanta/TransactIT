package com.payments.TransactionRecontilliation.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.payments.TransactionRecontilliation.models.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    

}
