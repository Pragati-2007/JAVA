package arrays;

public class zerosatbeginning {
	public static void main(String[] args) {
		int[] arr = {0, 5, 0, 3, 8, 0, 2};

        int index = arr.length - 1;

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index--;
            }
        }

        while (index >= 0) {
            arr[index] = 0;
            index--;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
	

      	