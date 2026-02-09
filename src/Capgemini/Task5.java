package Capgemini;
import java.util.*;
public class Task5 {
	static boolean isValidEmail(String email) {
		String check="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		return email.matches( check);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String email=sc.nextLine();
		if(isValidEmail(email)) {
			System.out.println("Valid");
		}else {
			System.out.println("Invalid");
		}

	}

}
