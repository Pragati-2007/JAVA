
package classandObject;

class CollegeStaticData {

    static String collegeName = "KGISL Institute of Technology";

    static void displayCollege() {
        System.out.println("College Name: " + collegeName);
    }
}

public class CollegeStatic {

    public static void main(String[] args) {

        CollegeStaticData.displayCollege();
    }
}
