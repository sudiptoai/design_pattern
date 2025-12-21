package com.java.pattern.observer;

import com.java.pattern.observer.models.BalanceSheet;
import com.java.pattern.observer.interfaces.ExpenseObserver;
import com.java.pattern.observer.models.Expense;

public class BalanceSheetObserver implements ExpenseObserver {

    private final BalanceSheet balanceSheet;

    public BalanceSheetObserver(BalanceSheet balanceSheet) {
        this.balanceSheet = balanceSheet;
    }

    @Override
    public void onExpenseAdded(Expense expense) {
        balanceSheet.addExpene(expense.getAmount(), expense.getUser);
    }
}
