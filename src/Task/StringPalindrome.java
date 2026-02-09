package Task;
import java.util.*;
public class StringPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String S=sc.nextLine();
		String rev=new StringBuilder(S).reverse().toString();
		if(S.equals(rev))
			System.out.println("palindrome");
		else
			System.out.println("not palindrome");
		

	}

}
/* String Palindrome Scenario
Scenario:
A verification system checks if a given input string is a palindrome (same forward and backward).
Question Focus:
How will you determine whether the string is a palindrome?
Explanation:
The original string is compared with its reversed version to validate symmetry.
Input:
Input = madam
Output:
Palindrome = Yes*/