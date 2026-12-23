package String;
import java.util.*;
public class REemoveCharFromAString {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a string:");
	        String s = sc.nextLine();

	        String result = "";

	        for (int i = 0; i < s.length(); i++) {

	            char ch = s.charAt(i);

	            if ((ch >= 'A' && ch <= 'Z') ||
	                (ch >= 'a' && ch <= 'z')) {

	                result = result + ch;
	            }
	        }

	        System.out.println("Result: " + result);
	}

}
