package workshop9;


/**
 * Write a description of class currentAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class currentAccount extends BankAccount{
    protected double overdraftLimit;

    public currentAccount(int accountNumber, String accountholderName, double balance, double overdraftLimit) {
        super(accountNumber, accountholderName, balance);
        this.overdraftLimit = overdraftLimit;
    }
    boolean withdraw(double amount){
        if (amount <= balance+overdraftLimit){
            balance = balance - amount;
            return true;
        }
        return false;
    }

}