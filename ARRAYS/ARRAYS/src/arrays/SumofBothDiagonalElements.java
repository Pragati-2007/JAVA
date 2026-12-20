package arrays;

public class SumofBothDiagonalElements {

	public static void main(String[] args) {
		int a[][] = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };

	        int n = a.length;
	        int sum = 0;

	        for (int i = 0; i < n; i++) {
	            sum = sum + a[i][i];
	            sum = sum + a[i][n - 1 - i];
	        }

	        if (n % 2 == 1) {
	            sum = sum - a[n / 2][n / 2];
	        }

	        System.out.println("Diagonal Sum = " + sum);

	}

}
