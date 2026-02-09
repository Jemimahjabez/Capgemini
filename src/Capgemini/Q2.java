//Find the Smallest Sum of consecutive Number from given Array. 
package Capgemini;
import java.util.*;
public class Q2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n: ");
		int n=sc.nextInt();
		int [] arr=new int[n];
		System.out.println("Enter ele: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int minsum=arr[0]+arr[1];
		for (int i=1;i<n-1;i++) {
			int cursum=arr[i]+arr[i+1];
			if(cursum<minsum) {
				minsum=cursum;
			}
		}
		System.out.println(minsum);
	}

}
