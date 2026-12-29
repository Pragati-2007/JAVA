
package classandObject;

class BankStaticData {

    static String bankName = "State Bank of India";

    String accountHolder;

    void display() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println();
    }
}

public class BankStatic {

    public static void main(String[] args) {

        BankStaticData b1 = new BankStaticData();
        BankStaticData b2 = new BankStaticData();

        b1.accountHolder = "Pragathi";
        b2.accountHolder = "Priya";

        b1.display();
        b2.display();
    }
}
