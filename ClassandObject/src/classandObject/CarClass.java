
package classandObject;

class Car {

    String color;
    int speed;

    void accelerate() {
        speed = speed + 20;
        System.out.println("After Acceleration: " + speed);
    }

    void brake() {
        speed = speed - 10;
        System.out.println("After Brake: " + speed);
    }
}

public class CarClass {

    public static void main(String[] args) {

        Car c1 = new Car();

        c1.color = "Red";
        c1.speed = 40;

        System.out.println("Color: " + c1.color);
        System.out.println("Initial Speed: " + c1.speed);

        c1.accelerate();
        c1.brake();
    }
}
