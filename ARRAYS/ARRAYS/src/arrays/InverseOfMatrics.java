package arrays;

public class InverseOfMatrics {

	public static void main(String[] args) {
		  double a[][] = {
		            {1, 2},
		            {3, 4}
		        };

		        double det = a[0][0] * a[1][1]
		                   - a[0][1] * a[1][0];

		        if (det == 0) {
		            System.out.println("Inverse does not exist");
		        } else {
		            double inv[][] = new double[2][2];

		            inv[0][0] = a[1][1] / det;
		            inv[0][1] = -a[0][1] / det;
		            inv[1][0] = -a[1][0] / det;
		            inv[1][1] = a[0][0] / det;

		            System.out.println("Inverse Matrix:");

		            for (int i = 0; i < 2; i++) {
		                for (int j = 0; j < 2; j++) {
		                    System.out.print(inv[i][j] + " ");
		                }
		                System.out.println();
		            }
		        }
	}

}
