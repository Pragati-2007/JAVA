package Inheritance;
class Person9 {

    String name = "Pragathi";
    int age = 19;
}

class Student9 extends Person9 {

    int rollNo = 101;

    void displayStudent() {

        System.out.println("Student Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
    }
}

class Teacher9 extends Person9 {

    String subject = "Java";

    void displayTeacher() {

        System.out.println("Teacher Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Subject: " + subject);
    }
}

public class Hierarchicalinheritance1 {

	public static void main(String[] args) {
		Student9 s = new Student9();
        Teacher9 t = new Teacher9();

        s.displayStudent();

        t.displayTeacher();
		
	}

}
