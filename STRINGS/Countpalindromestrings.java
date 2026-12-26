package String;

public class Countpalindromestrings {

	public static void main(String[] args) {
		String[] a = {"Madam", "Apple", "Level", "Cat"};
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            String rev = "";

            for (int j = a[i].length() - 1; j >= 0; j--) {
                rev = rev + a[i].charAt(j);
            }

            if (a[i].equalsIgnoreCase(rev)) {
                count++;
            }
        }

        System.out.println("Palindrome Count: " + count);

	}

}
