package Task;
import java.util.*;
public class StringCompare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String Stored="Admin@123";
		if(s.equals(Stored))
			System.out.println("Login successful");
		else
			System.out.println("Login Failed");

	}

}
/*String Comparison Scenario
Scenario:
A login system compares the entered password with the stored password. The system should be case-sensitive.
Question Focus:
How will you correctly compare two strings to ensure proper authentication?
Explanation:
Proper string comparison ensures that even small differences (like uppercase/lowercase) are detected. This avoids unauthorized access.
Input:
Stored Password = Admin@123
Entered Password = admin@123
Output:
Login failed (case mismatch)*/