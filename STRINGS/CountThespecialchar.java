package String;
import java.util.*;
public class CountThespecialchar {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)) {

                count++;

            }
        }

        System.out.println("Special characters count: " + count);
	}

}
