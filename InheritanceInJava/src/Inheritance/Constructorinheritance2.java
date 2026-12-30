package Inheritance;
class Person13 {

    String name;
    int age;

    Person13(String name, int age) {

        this.name = name;
        this.age = age;
    }
}

class Student13 extends Person13 {

    int rollNo;
    String department;

    Student13(String name, int age, int rollNo, String department) {

        super(name, age);

        this.rollNo = rollNo;
        this.department = department;
    }
}

class CollegeStudent13 extends Student13 {

    String collegeName;
    int year;

    CollegeStudent13(String name, int age, int rollNo,
            String department, String collegeName, int year) {

        super(name, age, rollNo, department);

        this.collegeName = collegeName;
        this.year = year;
    }

    void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Department: " + department);
        System.out.println("College Name: " + collegeName);
        System.out.println("Year: " + year);
    }
}
public class Constructorinheritance2 {

	public static void main(String[] args) {
		 CollegeStudent13 c = new CollegeStudent13(
	                "Pragathi", 19, 101, "CSBS",
	                "KGISL Institute of Technology", 3);

	        c.displayDetails();

	}

}
