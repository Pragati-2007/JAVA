package Inheritance;

class Shape11 {

    void display() {
        System.out.println("Calculating Area");
    }
}

class Circle11 extends Shape11 {

    double radius = 5;

    void calculateArea() {

        double area = 3.14 * radius * radius;

        System.out.println("Circle Area: " + area);
    }
}

class Rectangle11 extends Shape11 {

    int length = 10;
    int breadth = 5;

    void calculateArea() {

        int area = length * breadth;

        System.out.println("Rectangle Area: " + area);
    }
}
public class Hierarchicalinheritance3 {

	public static void main(String[] args) {
		Circle11 c = new Circle11();
        Rectangle11 r = new Rectangle11();

        c.display();
        c.calculateArea();

        r.display();
        r.calculateArea();
		

	}

}
