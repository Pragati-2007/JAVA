package String;

public class Convertallstringsintouppercase {

	public static void main(String[] args) {
		 String[] a = {"apple", "banana", "orange"};

	        for (int i = 0; i < a.length; i++) {
	            a[i] = a[i].toUpperCase();
	        }

	        for (int i = 0; i < a.length; i++) {
	            System.out.println(a[i]);
	        }

	}

}
