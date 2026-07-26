package com.payments.TransactionRecontilliation.controller;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.payments.TransactionRecontilliation.models.Transaction;
import com.payments.TransactionRecontilliation.models.TransactionDTO;
import com.payments.TransactionRecontilliation.models.TransactionResponseDTO;
import com.payments.TransactionRecontilliation.repository.TransactionRepository;

@RestController
public class TransactionController {
    private final TransactionRepository transactionRepository;
   

    public TransactionController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }
    

    @PostMapping("/transactions")
    public TransactionResponseDTO createTransaction(@RequestBody TransactionDTO transactionDTO) {
        Transaction transaction = new Transaction(
            transactionDTO.getTransactionType(),
            transactionDTO.getReferenceId(),
            transactionDTO.getAmount(),
            "PENDING" // Set the initial status to PENDING
        );
        Transaction savedTransaction = transactionRepository.save(transaction);
        return new TransactionResponseDTO(savedTransaction.getTransactionId(), savedTransaction.getTransactionType(), savedTransaction.getReferenceId(), savedTransaction.getAmount(), savedTransaction.getStatus());
    }

    @GetMapping("/transactions/{id}")
    public TransactionResponseDTO getTransaction(@PathVariable Long id) {
        Optional<Transaction> transaction = transactionRepository.findById(id);
        if (transaction.isPresent()) {
           
            return new TransactionResponseDTO(
                transaction.get().getTransactionId(),
                transaction.get().getTransactionType(),
                transaction.get().getReferenceId(),
                transaction.get().getAmount(),
                transaction.get().getStatus()
            );
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Transaction not found");
        }
    }
    
}
