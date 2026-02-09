package Capgemini;
//Find the Power without using math.pow function. 
import java.util.*;
public class Q3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int exp=sc.nextInt();
		int result=1;
		for(int i=1;i<=exp;i++) {
			result*=a;
		}
		System.out.println(result);
	}

}
