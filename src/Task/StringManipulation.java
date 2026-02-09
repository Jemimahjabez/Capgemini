package Task;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class StringManipulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		//String ts = sc.nextLine();
		//System.out.println(ts + "_" + s);
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
		String timestamp = now.format(formatter);
		System.out.println(timestamp + "_" + s);
	}

}
/*String Manipulation Scenario
Scenario:
A file upload system renames files by adding a timestamp before the file name to avoid duplicate names.
Question Focus:
How will you modify the original file name string to include the timestamp?
Explanation:
String concatenation and formatting are used to create a new unique file name based on the original string.
Input:
Original File Name = resume.pdf
Timestamp = 20260129
Output:
New File Name = 20260129_resume.pdf*/