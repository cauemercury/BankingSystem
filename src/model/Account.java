package model;

public abstract class Account implements BankingOperations{
    private int accountNumber;
    private double balance;
    private String accountType;

    public Account(int accountNumber, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public abstract void displayInformation();

    public void deposit(double value) {
        System.out.println("Depositing value " + value + ". Current balance: " + balance);
        balance += value;
        System.out.println("Amount deposited successfully, current balance: " + balance);
    }

    public void sake(double value) {
        System.out.println("Withdrawing value " + value + ". Current balance: " + balance);
        balance -= value;
        System.out.println("Amount withdrawn successfully, current balance: " + balance);
    }

    public void transfer(double value) {
        System.out.println("Transferring value " + value + ". Current balance: " + balance);
        balance -= value;
        System.out.println("Amount transferred successfully, current balance: " + balance);
    }
}
