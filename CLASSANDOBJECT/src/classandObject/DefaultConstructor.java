
package classandObject;

class StudentInfo {
    String name;
    int age;

    StudentInfo() {
        name = "Pragathi";
        age = 19;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class DefaultConstructor {

    public static void main(String[] args) {

        StudentInfo s1 = new StudentInfo();

        s1.display();
    }
}
