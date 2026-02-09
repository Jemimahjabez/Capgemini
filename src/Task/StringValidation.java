package Task;
import java.util.*;
public class StringValidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		if(s.length()>= 5 && s.length()<=12 && s.matches("[A-Za-z]+")) {
			System.out.println("Valid");
		}else {
			System.out.println("Invalid");
		}

	}

}
/*String Validation Scenario
Scenario:
A registration system accepts usernames. The username should not contain spaces, special characters, or digits.
It must contain only alphabets and should be between 5 to 12 characters.
Question Focus:
How will you validate the string to ensure it follows all the rules?
Explanation:
String methods and pattern checks are used to verify length, allowed characters, and format. This prevents invalid usernames and improves data quality.
Input:
Username = Hrlllo123
Output:
Invalid username (contains digits)*/