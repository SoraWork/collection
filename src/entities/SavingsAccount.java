package entities;

import java.io.IOException;

public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String ownerName, double initialBalance, double interestRate) {
        super(accountNumber, ownerName, initialBalance);
        this.interestRate = interestRate;
    }
    @Override
    public void withdraw(double amount) {
        if (amount > getBalance() * 0.5) {
            System.out.println("Lỗi: Không thể rút quá 50% số dư tiết kiệm!");
            return;
        }
        super.withdraw(amount);
    }


}
