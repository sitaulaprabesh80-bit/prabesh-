package workshop9;


/**
 * Write a description of class permanentEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PermanentEmployee extends Employees {
    protected double HRA;
    protected double DA;
    public PermanentEmployee(int employeeID,String name,double basicSalary,double HRA,double DA){
        super(employeeID,name,basicSalary);
        this.HRA=HRA;
        this.DA=DA;

    }
    double calculateTotalSalary(){
        double total=basicSalary+HRA+DA+super.calculateBonus();
        return total;
    }


}