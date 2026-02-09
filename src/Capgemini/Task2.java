package Capgemini;
import java.util.*;
public class Task2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		char[] ch=s.toCharArray();
		Arrays.sort(ch);
		String sorted=new String(ch);
		System.out.println(sorted);

	}

}
