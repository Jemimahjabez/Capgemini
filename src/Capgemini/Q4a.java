//Find the negative Power without using math.pow function.Reverse the String with and without recursion
package Capgemini;
import java.util.*;
public class Q4a {
	public static void main(String[]args) {
		Scanner sc=new Scanner (System.in);
		//Find Negative Power (without Math.pow())
		 int a=sc.nextInt();
		  
		int exp=sc.nextInt();
		double result=1.0;
		int posiexp=-exp;
		for(int i=1;i<=posiexp;i++) {
			result*=a;
		}
		result=1/result;
		System.out.println(result);
		
		
	}

}
