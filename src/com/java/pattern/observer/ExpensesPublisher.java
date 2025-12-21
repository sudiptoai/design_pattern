package com.java.pattern.observer;

import com.java.pattern.observer.interfaces.ExpenseObserver;
import com.java.pattern.observer.models.Expense;

import java.util.ArrayList;
import java.util.List;

public class ExpensesPublisher {
    private final List<ExpenseObserver> observers = new ArrayList<>();

    public void register(ExpenseObserver expenseObserver){
        observers.add(expenseObserver);
    }

    public void notifyObserver(Expense expense){
        observers.forEach(o -> o.onExpenseAdded(expense));
    }
}
