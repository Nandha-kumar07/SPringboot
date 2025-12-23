package com.learning.learningplatform.controller;

import com.learning.learningplatform.entity.Transaction;
import com.learning.learningplatform.entity.TransactionType;
import com.learning.learningplatform.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public Transaction createTransaction(Principal principal, 
                                        @RequestParam Double amount, 
                                        @RequestParam TransactionType type) {
        String email = principal.getName();
        return transactionService.createTransaction(email, amount, type);
    }

    @GetMapping("/my")
    public List<Transaction> getMyTransactions(Principal principal) {
        String email = principal.getName();
        return transactionService.getTransactionsByUser(email);
    }
}
