//1, -2, 6, -15, 31, -56, … N
package Capgemini;
import java.util.Scanner;
public class S1 {
	public static void main(String[] args) {
		 Scanner sc= new Scanner(System.in);
		 System.out.print("Enter n");
		 int n=sc.nextInt();
		 int result=1;
		 System.out.print(result+" ");
		 for(int i=1;i<n;i++) {
			 result+=Math.pow(i, 2);
			 if(i%2==0) {
				 System.out.print(result+" ");
			 }
			 else {
				 System.out.print(-1*result+" ");
			 }
		 }
	 }
}