
package classandObject;

class CounterData {

    static int count = 0;

    CounterData() {
        count++;
    }

    static void displayCount() {
        System.out.println("Total Objects: " + count);
    }
}

public class Counter {

    public static void main(String[] args) {

        CounterData c1 = new CounterData();
        CounterData c2 = new CounterData();
        CounterData c3 = new CounterData();
        CounterData c4 = new CounterData();

        CounterData.displayCount();
    }
}
