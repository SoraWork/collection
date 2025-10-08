package entities;

public class Account {
    private String accountNumber;
    private double balance;
    private String ownerName;

    public Account(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    protected void setBalance(double newBalance) {
        this.balance = newBalance;
    }

    protected boolean hasEnoughBalance(double amount) {
        return getBalance() >= amount;
    }

    public void withdraw(double amount) {
        if (hasEnoughBalance(amount)) {
            setBalance(getBalance() - amount);
            System.out.println("Rút thành công từ tài khoản cơ bản: " + amount);
        } else {
            System.out.println("Lỗi: Số dư không đủ!");
        }
    }
    public void withdraw(double amount, String note) {
        System.out.println("Ghi chú: " + note);
        withdraw(amount);
    }
}