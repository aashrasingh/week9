package week09;


/**
 * Write a description of class Employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Employee
{
    int employeeId;
    String name;
    double basicSalary;
    
    public Employee(int employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double calculateBonus() {
        return 0.10 * basicSalary;
    }

    public void displayEmployee() {
        System.out.println("ID: " + employeeId + ", Name: " + name + ", Basic Salary: " + basicSalary);
    }
}