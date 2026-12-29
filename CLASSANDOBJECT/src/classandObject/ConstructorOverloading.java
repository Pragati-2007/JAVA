package classandObject;

class StudentConstructor {

    int id;
    String name;
    int marks;

    // Default Constructor
    StudentConstructor() {
        id = 0;
        name = "Unknown";
        marks = 0;
    }
    StudentConstructor(int i) {

  
   
        id = i;
        name = "Unknown";
        marks = 0;
    }

    // Three Parameter Constructor
    StudentConstructor(int i, String n,int m) {
        id = i;
        name = n;
        marks = m;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("----------------");
    }
}

public class ConstructorOverloading {

    public static void main(String[] args) {

    	StudentConstructor s1 = new StudentConstructor(101, "Arun",90);
    	StudentConstructor s2 = new StudentConstructor(102, "Anu",95);
    	s1.display();
        s2.display();
        
    }
}
