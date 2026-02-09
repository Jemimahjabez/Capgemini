package Capgemini;
import java.util.*;
public class Q4b {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		/*Reverse a String Without Recursion*/
		String s=sc.nextLine();
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev+=s.charAt(i);
		}
		System.out.println(rev);
	}

}
