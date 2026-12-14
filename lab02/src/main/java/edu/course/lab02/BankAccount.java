package edu.course.lab02;

public final class BankAccount {

    private final int balance;

    public BankAccount(int initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.balance = initialBalance;
    }

    public int getBalance() {
        return balance;
    }

    public BankAccount deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        return new BankAccount(balance + amount);
    }

    public BankAccount withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds for withdrawal");
        }
        return new BankAccount(balance - amount);
    }

    public BankAccount withdrawWithInterest(int amount, double percent) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds for withdrawal");
        }
        double total = amount + amount * percent / 100;
        if (total > balance) {
            throw new IllegalStateException("Insufficient funds for withdrawal with interest");
        }
        return new BankAccount(balance - (int) total);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BankAccount)) return false;
        BankAccount that = (BankAccount) o;
        return balance == that.balance;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(balance);
    }
}