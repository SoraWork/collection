package service;

import entities.Account;

public class BankSystemService {
    public static void processWithdrawals(Account[] accounts, double amount) {
        for (Account acc : accounts) {
            System.out.println("\nXử lý rút " + amount + " từ tài khoản " + acc.getAccountNumber());
            acc.withdraw(amount);
            System.out.println("Số dư còn lại: " + acc.getBalance());
        }
    }
}
