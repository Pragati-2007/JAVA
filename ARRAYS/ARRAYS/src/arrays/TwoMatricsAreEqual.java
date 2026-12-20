package arrays;

public class TwoMatricsAreEqual {

	public static void main(String[] args) {
		int a[][] = {
	            {1, 2},
	            {3, 4}
	        };

	        int b[][] = {
	            {1, 2},
	            {3, 4}
	        };

	        boolean equal = true;

	        if (a.length != b.length ||
	            a[0].length != b[0].length) {
	            equal = false;
	        } else {
	            for (int i = 0; i < a.length; i++) {
	                for (int j = 0; j < a[0].length; j++) {
	                    if (a[i][j] != b[i][j]) {
	                        equal = false;
	                    }
	                }
	            }
	        }

	        if (equal) {
	            System.out.println("Equal");
	        } else {
	            System.out.println("Not Equal");
	        }
		

	}

}
