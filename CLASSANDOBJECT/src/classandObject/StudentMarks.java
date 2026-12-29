
package classandObject;

class StudentMarks1 {

    private int marks;

    public void setMarks(int m) {
        if (m >= 0 && m <= 100) {
            marks = m;
        } else {
            System.out.println("Invalid Marks");
        }
    }

    public int getMarks() {
        return marks;
    }
}

public class StudentMarks {

    public static void main(String[] args) {

        StudentMarks1 s1 = new StudentMarks1();

        s1.setMarks(90);

        System.out.println("Student Marks: " + s1.getMarks());

        s1.setMarks(120);
    }
}
