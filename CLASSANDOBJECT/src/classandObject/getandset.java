package classandObject;

class Student2 {
    private int age;

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class getandset {
    public static void main(String[] args) {

        Student2 s = new Student2();

        s.setAge(24);

        System.out.println(s.getAge());
    }
}