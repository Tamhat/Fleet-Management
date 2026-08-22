package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface ExpenseRepository {
    Expense save(Expense entity);
    Optional<Expense> findById(Long id);
    List<Expense> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
