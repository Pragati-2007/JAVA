package arrays;

public class transporseofmatrix {

	public static void main(String[] args) {
		  int a[][] = {
		            {1, 2},
		            {3, 4}
		        };

		        int rows = a.length;
		        int cols = a[0].length;

		        for (int i = 0; i < cols; i++) {
		            for (int j = 0; j < rows; j++) {
		                System.out.print(a[j][i] + " ");
		            }
		            System.out.println();
		        }
		    }

	}


