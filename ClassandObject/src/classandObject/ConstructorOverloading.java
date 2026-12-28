
package classandObject;

class Student {

    int id;
    String name;
    int marks;

    Student() {
        id = 0;
        name = "Unknown";
        marks = 0;
    }

   
    Student(int i) {
        id = i;
        name = "Unknown";
        marks = 0;
    }

    
    Student(int i, String n, int m) {
        id = i;
        name = n;
        marks = m;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("----------------");
    }
}

public class ConstructorOverloading {

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student(102);

        Student s3 = new Student(103, "Anu", 95);

        s1.display();
        s2.display();
        s3.display();
    }
}
