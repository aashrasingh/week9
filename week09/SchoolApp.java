package week09;


/**
 * Write a description of class SchoolApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SchoolApp
{
    public static void main(String[] args)
    {
        Teacher t1= new Teacher(3201, "Rohit", 60000, "IS", 4000);
        t1.calculateAnnualSalary();
        
        Staff s1= new Staff(1102, "Gracy", 55000, 9, 450);
        s1.calculateSalary();
    }
}