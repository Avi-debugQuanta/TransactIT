package com.payments.TransactionRecontilliation.models;


import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    private String transactionType;

    private String referenceId;

    private Double amount;

    private String status;

    protected Transaction() {}

    public Transaction( String transactionType, String referenceId, Double amount, String status) {
        this.transactionType = transactionType;
        this.referenceId = referenceId;
        this.amount = amount;
        this.status = status;
    }

    public Long getTransactionId() {
        return transactionId;
    }
    
    public String getTransactionType() {
        return transactionType;
    }
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType; }
    
    public String getReferenceId() {
        return referenceId;
    }
   
    public Double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;  
    } 
    public void setStatus(String status) {
        this.status = status;
    }      
}
