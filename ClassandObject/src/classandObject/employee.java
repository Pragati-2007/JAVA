package classandObject;

public class employee{

    int employeeId;
    String employeeName;
    double salary;

    public static void main(String[] args) {

        Employee obj1 = new Employee();

        obj1.employeeId = 101;
        obj1.employeeName = "Arun";
        obj1.salary = 25000;

        Employee obj2 = new Employee();

        obj2.employeeId = 102;
        obj2.employeeName = "Priya";
        obj2.salary = 30000;

        System.out.println(obj1.employeeId);
        System.out.println(obj1.employeeName);
        System.out.println(obj1.salary);

        System.out.println(obj2.employeeId);
        System.out.println(obj2.employeeName);
        System.out.println(obj2.salary);
    }
}
