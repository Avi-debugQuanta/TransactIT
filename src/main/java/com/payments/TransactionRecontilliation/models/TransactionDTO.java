package com.payments.TransactionRecontilliation.models;


public class TransactionDTO {
   private String transactionType;
    private String referenceId;
    private Double amount;
    private String status;

    public TransactionDTO(String transactionType, String referenceId, Double amount, String status) {
        this.transactionType = transactionType;
        this.referenceId = referenceId;
        this.amount = amount;
        this.status = status;
    }
    public String getTransactionType() {
        return transactionType;
    }
    public String getReferenceId() {
        return referenceId; }
    public Double getAmount() {
        return amount;}


    
}
