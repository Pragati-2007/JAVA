package String;

public class longestandshorteststring {

	public static void main(String[] args) {
		String[] a = {"Apple", "Banana", "Cat", "Elephant"};

        String longest = a[0];
        String shortest = a[0];

        for (int i = 0; i < a.length; i++) {
            if (a[i].length() > longest.length()) {
                longest = a[i];
            }

            if (a[i].length() < shortest.length()) {
                shortest = a[i];
            }
        }

        System.out.println("Longest: " + longest);
        System.out.println("Shortest: " + shortest);

	}

}
