package com.bank.app;

import java.util.*;

import com.bank.model.Account;

import service.Bank;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            try {
                System.out.println("\n----- BANK MENU -----");
                System.out.println("1. Create Account");
                System.out.println("2. Perform Operations");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        System.out.print("Enter Name: ");
                        sc.nextLine(); 
                        String name = sc.nextLine();
                        bank.createAccount(name);
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        int acc = sc.nextInt();
                        Account a = bank.getAccount(acc);

                        while (true) {
                            System.out.println("\n--- ACCOUNT MENU ---");
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Transfer");
                            System.out.println("4. Show Balance");
                            System.out.println("5. Back");
                            System.out.print("Enter choice: ");
                            int op = sc.nextInt();

                            if (op == 5) break;

                            switch (op) {
                                case 1:
                                    System.out.print("Enter amount: ");
                                    a.deposit(sc.nextDouble());
                                    break;

                                case 2:
                                    System.out.print("Enter amount: ");
                                    a.withdraw(sc.nextDouble());
                                    break;

                                case 3:
                                    System.out.print("Enter Receiver Account: ");
                                    int to = sc.nextInt();
                                    System.out.print("Enter Amount: ");
                                    bank.transfer(acc, to, sc.nextDouble());
                                    break;

                                case 4:
                                    System.out.println("Balance: ₹" + a.getBalance());
                                    break;
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Exiting...");
                        return;
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}