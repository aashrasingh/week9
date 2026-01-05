package week09;


/**
 * Write a description of class VehicleApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VehicleApp
{
    public static void main(String[] args)
    {
        Car c1= new Car(001, "Honda", 3200000, 4, "Petrol");
        c1.displayCarDetails();
        
        Bike b1= new Bike(022,"Duke", 200000, 222);
        b1.displayBikeDetails();
    }
}