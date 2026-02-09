//Check Two String which are reverse of each other or not. 
package Capgemini;
import java.util.*;
public class Q1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String: ");
		String s1=sc.nextLine();
		String s2=sc.nextLine();
		String rev=	new StringBuilder(s1).reverse().toString();
		if(rev.equals(s2)) {
			System.out.println("Match");
		}else {
			System.out.println("Not a Match");
		}
	}

}
