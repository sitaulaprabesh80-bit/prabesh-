package workshop9;


/**
 * Write a description of class payroll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Payroll {
    public static void main(String[] args) {
        PermanentEmployee pE=new PermanentEmployee(1,"harry",30000,3000,2000);
        ContractEmployee cE=new ContractEmployee(2,"kp oli",56000,15);
        pE.displayEmployee();;
        System.out.println("Total Salary is: "+pE.calculateTotalSalary());
        cE.displayEmployee();
        System.out.println("Total Salary is: "+cE.calculateTotalSalary());
    }
}