//1, -2, 4, -6, 7, -10, 10, -14 … N
package Capgemini;
import java.util.*;
public class S3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter n:");
		int n=sc.nextInt();
		int odd=1,even=2;
		for(int i=1;i<n;i++) {
			if(i%2 !=0) {
				System.out.print(odd+" ");
				odd+=3;
			}
			else {
				System.out.print(-even+" ");
				even+=4;
			}
		}
	}

}
