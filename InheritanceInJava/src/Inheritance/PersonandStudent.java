package Inheritance;
class Person5 {

    String name = "Pragathi";
    int age = 19;

}

class Student extends Person5 {

    int rollNo = 101;
    int marks = 90;

    void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);

    }
}

public class PersonandStudent {

	public static void main(String[] args) {
		 Student s = new Student();

	        s.displayDetails();

		

	}

}
