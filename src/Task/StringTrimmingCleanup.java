package Task;
import java.util.*;
public class StringTrimmingCleanup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		String s=sc.nextLine();
		String clean=s.trim();
		System.out.println(clean);

	}

}
/*String Trimming & Cleanup Scenario
Scenario:
A form input contains extra spaces before and after the user name.
Question Focus:
How will you clean the string before saving it to the database?
Explanation:
Leading and trailing spaces are removed to ensure clean and consistent data storage.
Input:
Name =   Sho  
Output:
Clean Name = Sho*/