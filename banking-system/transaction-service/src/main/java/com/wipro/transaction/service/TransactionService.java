package com.wipro.transaction.service;

import com.wipro.transaction.entity.Transaction;
import com.wipro.transaction.event.NotificationEvent;
import com.wipro.transaction.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final RestTemplate restTemplate;

    public TransactionService(TransactionRepository transactionRepository, RestTemplate restTemplate) {
        this.transactionRepository = transactionRepository;
        this.restTemplate = restTemplate;
    }

    @Transactional
    public Transaction deposit(String accountId, Double amount) {
        // Call Account Service to adjust balance
        String url = "http://localhost:8080/api/accounts/" + accountId + "/adjust";
        restTemplate.postForObject(url, amount, Void.class);

        Transaction transaction = new Transaction();
        transaction.setAccountId(accountId);
        transaction.setType("DEPOSIT");
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        Transaction savedTransaction = transactionRepository.save(transaction);

        // Send notification via REST
        NotificationEvent event = new NotificationEvent();
        event.setType("TRANSACTION_DEPOSIT");
        event.setAccountId(accountId);
        event.setDetails("Deposit of " + amount + " completed");
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return savedTransaction;
    }

    @Transactional
    public Transaction withdraw(String accountId, Double amount) {
        // Call Account Service to adjust balance
        String url = "http://localhost:8080/api/accounts/" + accountId + "/adjust";
        restTemplate.postForObject(url, -amount, Void.class);

        Transaction transaction = new Transaction();
        transaction.setAccountId(accountId);
        transaction.setType("WITHDRAWAL");
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        Transaction savedTransaction = transactionRepository.save(transaction);

        // Send notification via REST
        NotificationEvent event = new NotificationEvent();
        event.setType("TRANSACTION_WITHDRAWAL");
        event.setAccountId(accountId);
        event.setDetails("Withdrawal of " + amount + " completed");
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return savedTransaction;
    }

    public List<Transaction> getTransactions(String accountId) {
        return transactionRepository.findByAccountId(accountId);
    }
}