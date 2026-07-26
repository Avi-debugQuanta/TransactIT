package com.payments.TransactionRecontilliation.models;

public class TransactionResponseDTO {
    private Long transactionId;
    private String transactionType;
    private String referenceId;
    private Double amount;
    private String status;

    public TransactionResponseDTO(Long transactionId, String transactionType, String referenceId, Double amount, String status) {
        this.transactionId = transactionId;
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

    public String getReferenceId() {
        return referenceId;
    }

    public Double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }
}
