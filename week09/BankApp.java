package week09;


/**
 * Write a description of class BankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp
{
    public static void main(String[] args){
        System.out.println("Savings Account Operations");
        SavingsAccount s1 = new SavingsAccount("001", "John Smith", 1000.0, 2.5);
        s1.deposit(200.0);
        System.out.println("Current Balance: " + s1.getBalance());
        System.out.println("Calculated Interest: " + s1.calculateInterest());

        System.out.println("\nCurrent Account Operations");
        CurrentAccount c1 = new CurrentAccount("0021", "Lara Jones", 500.0, 500.0);
        
        c1.withdraw(800.0);
        System.out.println("Current Balance: " + c1.getBalance());
        c1.withdraw(1200.0);
        System.out.println("Current Balance: " + c1.getBalance());
    }
}