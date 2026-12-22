package String;
import java.util.*;
public class Validatepassword {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter password:");
	        String pass = sc.nextLine();

	        if (pass.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[@#$!%^&*]).{8,}")) {

	            System.out.println("Valid Password");

	        } else {

	            System.out.println("Invalid Password");
	        }

	        sc.close();
	    }
	}



	    		
	


	
