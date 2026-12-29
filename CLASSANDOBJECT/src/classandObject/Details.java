
package classandObject;

class Students2 {

    int rollNo;
    String name;
    int marks;

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class Details {

    public static void main(String[] args) {

        Students2 s1 = new Students2();

        s1.rollNo = 101;
        s1.name = "Pragathi";
        s1.marks = 90;

        s1.display();
    }
}
