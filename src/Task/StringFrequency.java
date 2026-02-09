package Task;
import java.util.*;
public class StringFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		int[] counts = new int[256];
		for (char c : s.toCharArray()) { 
			counts[c]++;
		}
		for (int i = 0; i < counts.length; i++) {
			if (counts[i] > 0) {
				System.out.println((char) i + " = " + counts[i]); 
				}
			}
		}
	}


/*String Frequency Scenario (Interview Favorite)
Scenario:
A text analysis system needs to count how many times each character appears in a user-entered message.
Question Focus:
How will you calculate character frequency using string operations?
Explanation:
The string is traversed character by character to maintain counts. This is used in analytics and data processing.
Input:
Text = hello
Output:
h = 1
e = 1
l = 2
o = 1*/