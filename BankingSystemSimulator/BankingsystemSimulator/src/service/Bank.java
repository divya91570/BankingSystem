package service;



import java.util.*;
import java.util.stream.Collectors;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.SavingsAccount;
import com.bank.model.Account;

public class Bank {
    private Map<Integer, Account> accounts = new HashMap<>();

    public int createAccount(String name) {
        int accNum = generateAccountNumber(name);
        accounts.put(accNum, new SavingsAccount(accNum, name));
        System.out.println("Account created successfully! Account Number: " + accNum);
        return accNum;
    }

    private int generateAccountNumber(String name) {
        return name.substring(0, 2).toUpperCase().hashCode() & 9999;
    }

    public Account getAccount(int accNo) throws AccountNotFoundException {
        if (!accounts.containsKey(accNo))
            throw new AccountNotFoundException("Account " + accNo + " Not Found!");
        return accounts.get(accNo);
    }

    public void transfer(int from, int to, double amount) throws Exception {
        Account a1 = getAccount(from);
        Account a2 = getAccount(to);

        try {
            a1.withdraw(amount);
            a2.deposit(amount);
            System.out.println("Transfer Successful!");
        } catch (Exception e) {
            throw e;
        }
    }

    public void listAccounts() {
        System.out.println("\nAll Accounts:");
        accounts.values().stream()
                .sorted(Comparator.comparing(Account::getHolderName))
                .forEach(a -> System.out.println(a.getAccountNumber() + " - " + a.getHolderName()));
    }
   
}
