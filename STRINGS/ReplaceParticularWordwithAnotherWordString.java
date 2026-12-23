package String;
import java.util.*;
public class ReplaceParticularWordwithAnotherWordString {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a sentence:");
	        String str = sc.nextLine();

	        System.out.println("Enter the word to replace:");
	        String oldWord = sc.nextLine();

	        System.out.println("Enter the new word:");
	        String newWord = sc.nextLine();

	        String result = str.replace(oldWord, newWord);

	        System.out.println("Updated String: " + result);
	}

}
