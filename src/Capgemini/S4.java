//1, 5, 8, 14, 27, 49, … N
package Capgemini;
import java.util.Scanner;
public class S4 {
	 public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.print("Enter n:");
		 int n=sc.nextInt();
		 int a=1, b=5, c=8;
		 System.out.print(a+" "+b+" "+c);
		 for (int i=3;i<n;i++){
			 int next=a+b+c;
			 System.out.print(" "+next);
			 a=b;
			 b=c;
			 c=next;
		 }
	 }

}
