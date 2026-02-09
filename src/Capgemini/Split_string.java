package Capgemini;
import java.util.*;
public class Split_string {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter s: ");
		String s=sc.nextLine();
		int mid=s.length()/2;
		String first=s.substring(0,mid);
		String last=s.substring(mid);
		System.out.print(first+" "+last);
	}

}
