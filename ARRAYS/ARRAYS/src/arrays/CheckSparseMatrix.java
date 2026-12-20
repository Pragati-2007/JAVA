package arrays;

public class CheckSparseMatrix {

	public static void main(String[] args) {
		 int a[][] = {
		            {0, 0, 3},
		            {0, 0, 0},
		            {4, 0, 0}
		        };

		        int zero = 0;
		        int nonZero = 0;

		        for (int i = 0; i < a.length; i++) {
		            for (int j = 0; j < a[0].length; j++) {

		                if (a[i][j] == 0) {
		                    zero++;
		                } else {
		                    nonZero++;
		                }
		            }
		        }

		        if (zero > nonZero) {
		            System.out.println("Sparse Matrix");
		        } else {
		            System.out.println("Not a Sparse Matrix");
		        }
		    }

	}


