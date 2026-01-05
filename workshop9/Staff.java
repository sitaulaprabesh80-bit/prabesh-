package workshop9;


/**
 * Write a description of class staff here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Staff extends Person {
    protected int workingHours;
    protected double ratePerHour;

    public Staff(int ID, String name, double basicSalary, int workingHours, double ratePerHour) {
        super(ID, name, basicSalary);
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }
    double calculateSalary() {
        return workingHours*ratePerHour;
    }
}