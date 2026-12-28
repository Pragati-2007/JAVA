
package classandObject;

class student {
    int id;
    String name;

    student(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class Constructor {

    public static void main(String[] args) {

        student s1 = new student(101, "Arun");
        student s2 = new student(102, "Anu");

        s1.display();
        s2.display();
    }
}
