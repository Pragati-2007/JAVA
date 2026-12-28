
package classandObject;

class Employee {

    int id;
    String name;
    double salary;

    // Parameterized Constructor
    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeClass {

    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Arun", 25000);

        e1.display();
    }
}
