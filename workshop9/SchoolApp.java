package workshop9;
import java.util.Stack;


/**
 * Write a description of class SchoolApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SchoolApp {
    public static void main(String[] args) {
        Teacher t=new Teacher(1,"harry",30000,"Science",4500);
        Staff s=new Staff(2,"kp oli",20000,25,300);
        System.out.println("Total annual salary of Teacher is: "+t.calculateAnnualSalary());
        System.out.println("Total salary of Staff is: "+s.calculateSalary());
        System.out.println("College Name= "+Person.collegeName);

    }
}