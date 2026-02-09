package Capgemini;
import java.util.Scanner;
public class Q30 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num, sum = 0;

        while (num > 0) {
            int d = num % 10;
            sum += d * d * d;
            num /= 10;
        }

        if (sum == temp)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not an Armstrong Number");
	}

}
