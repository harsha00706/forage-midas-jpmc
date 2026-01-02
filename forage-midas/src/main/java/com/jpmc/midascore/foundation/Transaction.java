package com.jpmc.midascore.foundation;

public class Transaction {

    private long senderId;
    private long recipientId;
    private double amount;

    public Transaction() {}

    public Transaction(long senderId, long recipientId, double amount) {
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.amount = amount;
    }

    public long getSenderId() {
        return senderId;
    }

    public long getRecipientId() {
        return recipientId;
    }

    public double getAmount() {
        return amount;
    }
}
