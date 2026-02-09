package Capgemini;
import java.util.*;
public class Substring {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter s:");
		String s=sc.nextLine();
		if(s.length()>=7) {
			String sub=s.substring(3,7);
			System.out.println(sub);
		}else {
			System.out.println("String is too short");
		}
	}

}
