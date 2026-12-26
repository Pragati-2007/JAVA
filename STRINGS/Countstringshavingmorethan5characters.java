package String;

public class Countstringshavingmorethan5characters {

	public static void main(String[] args) {
		  String[] a = {"Apple", "Orange", "Banana", "Cat"};
	        int count = 0;

	        for (int i = 0; i < a.length; i++) {
	            if (a[i].length() > 5) {
	                count++;
	            }
	        }

	        System.out.println("Count: " + count);

	}

}
