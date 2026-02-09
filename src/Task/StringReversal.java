package Task;
import java.util.*;
public class StringReversal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		int length = s.length();
		String pre = s.substring(0, length - 4); 
		String suf = s.substring(length - 4);
		String rev = new StringBuilder(suf).reverse().toString();
		System.out.println(pre+rev);
	}

}
/*String Reversal Scenario
Scenario:
A security system masks sensitive data by reversing part of a string before storing it.
Question Focus:
How will you reverse only the last 4 characters of a string?
Explanation:
Substring and reversal logic are applied only to a specific portion of the string.
Input:
Account Number = 1234567890
Output:
Masked Value = 1234560987*/