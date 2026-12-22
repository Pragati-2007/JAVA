package String;
import java.util.*;
public class ValidateEmail {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your email");
		String email=sc.nextLine();
		if (email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
			System.out.println("Validate Email");
			
      }else {
    	  System.out.println("Invalid");
      }
		
	}
	  
}	

