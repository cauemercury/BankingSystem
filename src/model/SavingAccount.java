package model;

public class SavingAccount extends Account implements Profitable{

    private double yieldRate;

    public SavingAccount(int accountNumber, double balance, String accountType, double yieldRate) {
        super(accountNumber, balance, accountType);
        this.yieldRate = yieldRate;
    }

    public double getYieldRate() {
        return yieldRate;
    }

    public void setYieldRate(double yieldRate) {
        this.yieldRate = yieldRate;
    }

    @Override
    public void monetize() {
        System.out.println("Monetizing value, current balance: " + getBalance());
        double valueRendered = getBalance() * yieldRate;
        double newBalance = getBalance() + valueRendered;
        setBalance(newBalance);
        System.out.println("Successfully capitalized value, current balance: " + getBalance());
    }


    @Override
    public void displayInformation() {
        System.out.println(
                "SavingAccount{" +
                        "accountNumber=" + getAccountType() +
                        ", balance=" + getBalance() +
                        ", accountType=" + getAccountType() +
                        ", yieldRate=" + yieldRate +
                        '}'
        );
    }
}
