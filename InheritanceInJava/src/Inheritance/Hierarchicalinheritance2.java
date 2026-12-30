package Inheritance;
class Vehicle10 {

    String brand = "Toyota";
    int speed = 120;
}

class Car10 extends Vehicle10 {

    int numberOfDoors = 4;

    void displayCar() {

        System.out.println("Car Details");
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

class Bike10 extends Vehicle10 {

    boolean helmetRequired = true;

    void displayBike() {

        System.out.println("Bike Details");
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Helmet Required: " + helmetRequired);
    }
}
public class Hierarchicalinheritance2 {

	public static void main(String[] args) {
		  Car10 c = new Car10();
	        Bike10 b = new Bike10();

	        c.displayCar();

	        b.displayBike();
	

	}

}
