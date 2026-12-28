package classandObject;

public class PalindromeNumber {

    boolean isPalindrome(int n) {

        int original = n;
        int rev = 0;

        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }

        return original == rev;
    }

    public static void main(String[] args) {

        PalindromeNumber obj = new PalindromeNumber();

        System.out.println(obj.isPalindrome(121));
    }
}