
package Inheritance;

class Person5 {

    String name;
    int age;

    Person5(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Employee extends Person5 {

    int employeeId;
    double salary;

    Employee(String name, int age, int employeeId, double salary) {

        super(name, age);

        this.employeeId = employeeId;
        this.salary = salary;
    }
}

class Manager extends Employee {

    String department;

    Manager(String name, int age, int employeeId,
            double salary, String department) {

        super(name, age, employeeId, salary);

        this.department = department;
    }

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}

public class Multilevelinheritance2 {

    public static void main(String[] args) {

        Manager m = new Manager("Pragathi", 19, 101, 25000, "IT");

        m.display();
    }
}
