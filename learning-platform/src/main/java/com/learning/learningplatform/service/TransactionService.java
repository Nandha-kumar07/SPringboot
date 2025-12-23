package com.learning.learningplatform.service;

import com.learning.learningplatform.entity.Transaction;
import com.learning.learningplatform.entity.TransactionType;
import com.learning.learningplatform.entity.User;
import com.learning.learningplatform.repository.TransactionRepository;
import com.learning.learningplatform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    public Transaction createTransaction(String email, Double amount, TransactionType type) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Transaction transaction = Transaction.builder()
                .user(user)
                .amount(amount)
                .type(type)
                .status("SUCCESS") // For demo purposes, we mark as SUCCESS
                .transactionDate(LocalDateTime.now())
                .build();

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactionsByUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return transactionRepository.findByUser(user);
    }
}
