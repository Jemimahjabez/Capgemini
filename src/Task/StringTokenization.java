package Task;
import java.util.*;
public class StringTokenization {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String S=sc.nextLine();
		String[] s1=S.split(",");
		
		for(String s2:s1) {
			System.out.println(s2.trim());
		}

	}

}
/*String Tokenization Scenario (Real World)
Scenario:
A log management system receives comma-separated values for error codes.
Question Focus:
How will you split and process each error code from the string?
Explanation:
Tokenization is used to separate values for individual processing.
Input:
Error Codes = E101,E205,E404,E500
Output:
Processed error codes individually*/