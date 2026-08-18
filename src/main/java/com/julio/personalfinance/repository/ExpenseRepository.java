package com.julio.personalfinance.repository;

import com.julio.personalfinance.entity.Expense;
import com.julio.personalfinance.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
	
	List<Expense> findByUser(User user);
}