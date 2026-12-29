package classandObject;

public class ReverseNumber {

    int reverseNumber(int n) {
        int rev = 0;

        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }

        return rev;
    }

    public static void main(String[] args) {

        ReverseNumber obj = new ReverseNumber();

        System.out.println(obj.reverseNumber(1234));
    }
}