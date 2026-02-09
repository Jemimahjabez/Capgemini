//1, 1, 2, 3, 5, 8, 13, … N
package Capgemini;
import java.util.Scanner;
public class S2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter n:");
		int n=sc.nextInt();
		int a=1,b=1;
		for (int i=1;i<n;i++) {
			System.out.print(a+" ");
			int next=a+b;
			a=b;
			b=next;
			
		}
	}

}