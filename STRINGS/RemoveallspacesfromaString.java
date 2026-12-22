package String;
import java.util.*;
public class RemoveallspacesfromaString {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a string:");
	        String str = sc.nextLine();

	        String result = str.replaceAll("\\s", "");

	        System.out.println("After removing spaces: " + result);

	}

}
