package Inheritance;
class Grandfather7 {

    int house = 1;

    void displayHouse() {
        System.out.println("House: " + house);
    }
}

class Father7 extends Grandfather7 {

    int car = 1;

    void displayCar() {
        System.out.println("Car: " + car);
    }
}

class Son7 extends Father7 {

    int bike = 1;

    void displayBike() {
        System.out.println("Bike: " + bike);
    }
}



public class Multilevelinheritance3 {

	public static void main(String[] args) {
		Son7 s = new Son7();

        s.displayHouse();
        s.displayCar();
        s.displayBike();
		

	}

}
