package entities;

public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String ownerName, double initialBalance, double overdraftLimit) {
        super(accountNumber, ownerName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        double totalAmount = amount + (amount * 0.01);
        if (getBalance() < totalAmount) {
            super.withdraw(totalAmount); // cha sẽ in "Số dư không đủ!"
        } else {
            if (getBalance() >= totalAmount - overdraftLimit) {
                setBalance(getBalance() - totalAmount);
                System.out.println("Rút thành công từ tài khoản vãng lai (có phí): " + amount);
            } else {
                System.out.println("Lỗi: Vượt quá giới hạn thấu chi!");
            }
        }

    }
}