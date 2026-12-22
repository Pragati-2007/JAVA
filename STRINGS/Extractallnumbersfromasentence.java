package String;
import java.util.*;
public class Extractallnumbersfromasentence {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a sentence:");
	        String str = sc.nextLine();

	        System.out.print("Numbers: ");

	        for (int i = 0; i < str.length(); i++) {

	            char ch = str.charAt(i);

	            if (Character.isDigit(ch)) {
	                System.out.print(ch);
	            }
	        }
	}

}
