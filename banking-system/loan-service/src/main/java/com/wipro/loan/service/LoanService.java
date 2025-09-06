package com.wipro.loan.service;





import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.wipro.loan.entity.Loan;
import com.wipro.loan.event.NotificationEvent;
import com.wipro.loan.repository.LoanRepository;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final RestTemplate restTemplate;

    public LoanService(LoanRepository loanRepository, RestTemplate restTemplate) {
        this.loanRepository = loanRepository;
        this.restTemplate = restTemplate;
    }

    @Transactional
    public Loan applyLoan(Loan loan) {
        loan.setStatus("ACTIVE");
        Loan savedLoan = loanRepository.save(loan);

        // Send notification
        NotificationEvent event = new NotificationEvent();
        event.setType("LOAN_APPLIED");
        event.setAccountId(loan.getAccountId());
        event.setDetails("Loan applied: Amount = " + loan.getAmount() + ", Interest Rate = " + loan.getInterestRate());
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return savedLoan;
    }

    @Transactional
    public Loan repayLoan(Long id, Double amount) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        if (!loan.getStatus().equals("ACTIVE")) {
            throw new RuntimeException("Cannot repay a non-active loan");
        }

        // Deduct from account balance
        String url = "http://localhost:8080/api/accounts/" + loan.getAccountId() + "/adjust";
        restTemplate.postForObject(url, -amount, Void.class);

        loan.setAmount(loan.getAmount() - amount);
        if (loan.getAmount() <= 0) {
            loan.setStatus("CLOSED");
        }
        Loan updatedLoan = loanRepository.save(loan);

        // Send notification
        NotificationEvent event = new NotificationEvent();
        event.setType("LOAN_REPAID");
        event.setAccountId(loan.getAccountId());
        event.setDetails("Loan repayment: Amount = " + amount + ", Remaining = " + updatedLoan.getAmount());
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return updatedLoan;
    }

    public Double calculateInterest(Long id) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        if (!loan.getStatus().equals("ACTIVE")) {
            throw new RuntimeException("Cannot calculate interest for a non-active loan");
        }
        double interest = loan.getAmount() * (loan.getInterestRate() / 100);
        
        // Send notification
        NotificationEvent event = new NotificationEvent();
        event.setType("LOAN_INTEREST_CALCULATED");
        event.setAccountId(loan.getAccountId());
        event.setDetails("Interest calculated: Amount = " + interest);
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return interest;
    }

    @Transactional
    public Loan closeLoan(Long id) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        if (!loan.getStatus().equals("ACTIVE")) {
            throw new RuntimeException("Loan already closed or inactive");
        }
        if (loan.getAmount() > 0) {
            throw new RuntimeException("Cannot close loan with outstanding balance");
        }
        loan.setStatus("CLOSED");
        Loan closedLoan = loanRepository.save(loan);

        // Send notification
        NotificationEvent event = new NotificationEvent();
        event.setType("LOAN_CLOSED");
        event.setAccountId(loan.getAccountId());
        event.setDetails("Loan closed");
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return closedLoan;
    }
}