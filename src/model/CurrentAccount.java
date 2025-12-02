package model;

public class CurrentAccount extends Account{

    private double limit;

    public CurrentAccount(int accountNumber, double balance, String accountType, double limit) {
        super(accountNumber, balance, accountType);
        this.limit = limit;
    }

    public double getLimit() {
        return limit;
    }

    public void setLimit(double limit) {
        this.limit = limit;
    }

    @Override
    public void displayInformation() {
        System.out.println(
                "CurrentAccount{" +
                "accountNumber=" + getAccountNumber() +
                ", balance=" + getBalance() +
                ", accountType=" + getAccountType() +
                ", limit=" + limit +
                '}'
        );
    }


    }

