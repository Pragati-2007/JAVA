
package classandObject;

class StudentDetails {

    String name;
    int rollNo;
    int marks;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
        System.out.println("----------------");
    }
}

public class StudentClass {

    public static void main(String[] args) {

        StudentDetails s1 = new StudentDetails();

        s1.name = "Arun";
        s1.rollNo = 101;
        s1.marks = 90;

        StudentDetails s2 = new StudentDetails();

        s2.name = "Anu";
        s2.rollNo = 102;
        s2.marks = 85;

        s1.display();
        s2.display();
    }
}
