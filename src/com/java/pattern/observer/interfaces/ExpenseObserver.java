package com.java.pattern.observer.interfaces;

import com.java.pattern.observer.models.Expense;

public interface ExpenseObserver {
    void onExpenseAdded(Expense expense);
}
