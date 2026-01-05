package workshop9;


/**
 * Write a description of class BankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp {
    public static void main(String[] args) {
        SavingAccount SA=new SavingAccount(1234,"harry",5600000,9);
        currentAccount cA=new currentAccount(12345,"kp oli",3700000,3000);
        SA.deposit(68000);
        System.out.println("Current Amount: "+SA.getBalance());
        cA.deposit(3000);
        boolean result=cA.withdraw(67000);
        if(result){
            System.out.println("Withdraw Successful");
        }
        else{
            System.out.println("Withdraw Failed");
        }
        System.out.println("Current Amount: "+cA.getBalance());

    }
}