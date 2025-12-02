import model.CurrentAccount;
import model.SavingAccount;

public class Main {
    public static void main(String[] args) {
        CurrentAccount cc = new CurrentAccount(1, 500, "Current", 100);
        cc.displayInformation();
        cc.deposit(100);
        cc.displayInformation();
        cc.sake(400);
        cc.displayInformation();
        cc.transfer(50);
        cc.displayInformation();

        SavingAccount cp = new SavingAccount(2, 200, "Saving", 0.2);
        cp.displayInformation();
        cp.monetize();
        cp.displayInformation();

    }
}
