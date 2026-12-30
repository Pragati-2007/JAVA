package Inheritance;

class Student8 {

    String name;
    int rollNo;

    Student8(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

class Exam8 extends Student8 {

    int mark1, mark2, mark3;

    Exam8(String name, int rollNo, int m1, int m2, int m3) {

        super(name, rollNo);

        mark1 = m1;
        mark2 = m2;
        mark3 = m3;
    }
}

class Result8 extends Exam8 {

    Result8(String name, int rollNo, int m1, int m2, int m3) {

        super(name, rollNo, m1, m2, m3);
    }

    void displayResult() {

        int total = mark1 + mark2 + mark3;
        double average = total / 3.0;

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}

public class Multilevelinheritance4 {

	public static void main(String[] args) {
		Result8 r = new Result8("Pragathi", 101, 90, 85, 95);

        r.displayResult();
		

	}

}
