package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void successfulDeposit() {
        BankAccount account = new BankAccount(0);
        account = account.deposit(100);
        assertEquals(100, account.getBalance());
    }

    @Test
    void successfulWithdrawal() {
        BankAccount account = new BankAccount(200);
        account = account.withdraw(50);
        assertEquals(150, account.getBalance());
    }

    @Test
    void exceptionOnNegativeInitialBalance() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(-10));
    }

    @Test
    void exceptionOnNegativeDeposit() {
        BankAccount account = new BankAccount(0);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-10));
    }

    @Test
    void exceptionOnZeroDeposit() {
        BankAccount account = new BankAccount(0);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
    }

    @Test
    void exceptionOnInsufficientFunds() {
        BankAccount account = new BankAccount(50);
        assertThrows(IllegalStateException.class, () -> account.withdraw(100));
    }

    @Test
    void exceptionOnNegativeWithdrawal() {
        BankAccount account = new BankAccount(100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-10));
    }

    @Test
    void exceptionOnZeroWithdrawal() {
        BankAccount account = new BankAccount(100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0));
    }
}
