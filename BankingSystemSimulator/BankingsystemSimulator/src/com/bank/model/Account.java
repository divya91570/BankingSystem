package com.bank.model;

import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;

public abstract class Account {
    private int accountNumber;
    private String holderName;
    protected double balance;

    public Account(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = 0.0;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public synchronized void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Deposit amount must be positive");
        balance += amount;
        System.out.println("Deposited ₹" + amount + " Successfully");
    }

    public synchronized void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) throw new InvalidAmountException("Withdraw amount must be positive");
        if (balance < amount) throw new InsufficientBalanceException("Insufficient balance");
        balance -= amount;
        System.out.println("Withdrawn ₹" + amount + " Successfully");
    }

    public double getBalance() {
        return balance;
    }
}



//package com.bank.model;
//
//public class Account {
//    private String accountNumber;
//    private String name;
//    private double balance;
//
//    public Account(String accountNumber, String name, double balance) {
//        this.accountNumber = accountNumber;
//        this.name = name;
//        this.balance = balance;
//    }
//
//    public String getAccountNumber() {
//        return accountNumber;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public double getBalance() {
//        return balance;
//    }
//
//    public synchronized void deposit(double amount) {
//        balance += amount;
//    }
//
//    public synchronized void withdraw(double amount) {
//        balance -= amount;
//    }
//}
//package com.bank.model;
//
//import com.bank.exception.InvalidAmountException;
//import com.bank.exception.InsufficientBalanceException;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Random;
//
//public class Account {
//    private final long accountNumber;
//    private final String holderName;
//    private double balance;
//    private final List<String> transactions = new ArrayList<>();
//
//    public Account(String holderName) {
//        this.holderName = holderName;
//        this.accountNumber = generateAccountNumber();
//        this.balance = 0.0;
//        transactions.add("Account opened for " + holderName + " (acc: " + accountNumber + ")");
//    }
//
//    private long generateAccountNumber() {
//        Random r = new Random();
//        return 100000 + r.nextInt(900000); // 6-digit
//    }
//
//    public long getAccountNumber() {
//        return accountNumber;
//    }
//
//    public String getHolderName() {
//        return holderName;
//    }
//
//    public synchronized double getBalance() {
//        return balance;
//    }
//
//    public synchronized void deposit(double amount) throws InvalidAmountException {
//        if (amount <= 0) throw new InvalidAmountException("Deposit amount must be > 0");
//        balance += amount;
//        transactions.add("Deposited: " + amount + " | Balance: " + balance);
//    }
//
//    public synchronized void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
//        if (amount <= 0) throw new InvalidAmountException("Withdrawal amount must be > 0");
//        if (amount > balance) throw new InsufficientBalanceException("Insufficient balance");
//        balance -= amount;
//        transactions.add("Withdrawn: " + amount + " | Balance: " + balance);
//    }
//
//    public synchronized void addTransferRecord(String record) {
//        transactions.add(record);
//    }
//
//    public List<String> getTransactions() {
//        // return a copy to avoid external mutation
//        return new ArrayList<>(transactions);
//    }
//
//    @Override
//    public String toString() {
//        return "Account{" +
//                "acc=" + accountNumber +
//                ", name='" + holderName + '\'' +
//                ", balance=" + balance +
//                '}';
//    }
//}
