
package classandObject;

class Rectangle {
    int length;
    int breadth;

    void calculateArea() {
        int area = length * breadth;
        System.out.println("Area: " + area);
    }

    void calculatePerimeter() {
        int perimeter = 2 * (length + breadth);
        System.out.println("Perimeter: " + perimeter);
    }
}

public class RectangleDemo {

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();

        r1.length = 10;
        r1.breadth = 5;

        r1.calculateArea();
        r1.calculatePerimeter();
    }
}
