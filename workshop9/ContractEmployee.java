package workshop9;


/**
 * Write a description of class ContractEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ContractEmployee extends Employees {
    protected int workingDays;

    public ContractEmployee(int employeeID, String name, double basicSalary, int workingDays) {
        super(employeeID, name, basicSalary);
        this.workingDays = workingDays;
    }
    double calculateTotalSalary(){
        double total=basicSalary*workingDays;
        return total;
    }
}