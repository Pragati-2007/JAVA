package String;
import java.util.*;
public class Sortstringsalphabetically {

	public static void main(String[] args) {
		String[] a = {"Orange", "Apple", "Banana", "Cat"};

        Arrays.sort(a);

        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
	}
}
