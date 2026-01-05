package workshop9;


/**
 * Write a description of class SavingAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SavingAccount extends BankAccount{
    protected double InterestRate;

    public SavingAccount(int accountNumber, String accountholderName, double balance, double InterestRate) {
        super(accountNumber, accountholderName, balance);
        this.InterestRate = InterestRate;
    }
    double calculateInterest(){
        return super.getBalance() * InterestRate / 100;
    }
}