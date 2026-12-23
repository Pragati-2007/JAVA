package DateTimeRormat;
import java.time.*;
import java.time.format.*;
public class CurrentDateAndTimeTogether {

	public static void main(String[] args) {
		 LocalDateTime now = LocalDateTime.now();

	        DateTimeFormatter formatter =
	            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

	        System.out.println("Current Date and Time: " + now.format(formatter));
	}

}
