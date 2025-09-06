package com.wipro.account.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.wipro.account.entity.Account;
import com.wipro.account.event.NotificationEvent;
import com.wipro.account.repository.AccountRepository;



@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final RestTemplate restTemplate;

    public AccountService(AccountRepository accountRepository, RestTemplate restTemplate) {
        this.accountRepository = accountRepository;
        this.restTemplate = restTemplate;
    }

    @Transactional
    public Account createAccount(Account account) {
        account.setAccountNumber(UUID.randomUUID().toString());
        account.setStatus("ACTIVE");
        if (account.getBalance() == null) {
            account.setBalance(0.0);
        }
        Account savedAccount = accountRepository.save(account);

        // Send notification via REST
        NotificationEvent event = new NotificationEvent();
        event.setType("ACCOUNT_CREATED");
        event.setAccountId(savedAccount.getAccountNumber());
        event.setDetails("New account created with type: " + account.getType());
        event.setRecipientEmail("user@example.com"); // Replace with actual user email
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return savedAccount;
    }

    @Transactional
    public Account updateAccount(Long id, Account accountDetails) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setType(accountDetails.getType());
        Account updatedAccount = accountRepository.save(account);

        // Send notification via REST
        NotificationEvent event = new NotificationEvent();
        event.setType("ACCOUNT_UPDATED");
        event.setAccountId(account.getAccountNumber());
        event.setDetails("Account type updated to: " + account.getType());
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return updatedAccount;
    }

    @Transactional
    public Account closeAccount(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setStatus("CLOSED");
        Account closedAccount = accountRepository.save(account);

        // Send notification via REST
        NotificationEvent event = new NotificationEvent();
        event.setType("ACCOUNT_CLOSED");
        event.setAccountId(account.getAccountNumber());
        event.setDetails("Account closed");
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return closedAccount;
    }

    @Transactional
    public Account adjustBalance(Long id, Double amount) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        if (account.getStatus().equals("CLOSED")) {
            throw new RuntimeException("Cannot adjust balance of closed account");
        }
        double newBalance = account.getBalance() + amount;
        if (newBalance < 0) {
            throw new RuntimeException("Insufficient funds");
        }
        account.setBalance(newBalance);
        Account updatedAccount = accountRepository.save(account);

        // Send notification via REST
        NotificationEvent event = new NotificationEvent();
        event.setType("BALANCE_ADJUSTED");
        event.setAccountId(account.getAccountNumber());
        event.setDetails("Balance adjusted by: " + amount + ", New balance: " + newBalance);
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return updatedAccount;
    }

    public Account getBalance(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }
}