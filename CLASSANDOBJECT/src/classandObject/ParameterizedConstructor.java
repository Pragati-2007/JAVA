
package classandObject;

class EmployeeInfo {
    int employeeId;
    String name;
    double salary;

    EmployeeInfo(int id, String n, double s) {
        employeeId = id;
        name = n;
        salary = s;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class ParameterizedConstructor {

    public static void main(String[] args) {

        EmployeeInfo e1 = new EmployeeInfo(101, "Pragathi", 30000);

        e1.display();
    }
}

