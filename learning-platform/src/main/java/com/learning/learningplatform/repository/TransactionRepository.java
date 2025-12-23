package com.learning.learningplatform.repository;

import com.learning.learningplatform.entity.Transaction;
import com.learning.learningplatform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUser(User user);
}
