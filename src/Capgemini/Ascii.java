package Capgemini;
import java.util.*;
public class Ascii {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter s: ");
		String s=sc.nextLine();
		for (int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			int ascii=(int)c; 
			System.out.println(ascii);
		}
			
	}

}
