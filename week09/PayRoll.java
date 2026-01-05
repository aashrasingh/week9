package week09;


/**
 * Write a description of class PayRoll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PayRoll
{
    public static void main(String[] args) {
        PermanentEmployee p1 = new PermanentEmployee(0041, "Andrew", 50000, 10000, 5000);
        System.out.println("Permanent Employee Details");
        p1.displayEmployee();
        System.out.println("Total Salary: " + p1.calculateTotalSalary());

        System.out.println();
        
        ContractEmployee c1 = new ContractEmployee(0032, "Austin", 2000, 22);
        System.out.println("Contract Employee Details");
        c1.displayEmployee();
        System.out.println("Total Salary: " + c1.calculateTotalSalary());
    }
}