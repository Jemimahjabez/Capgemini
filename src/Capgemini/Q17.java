package Capgemini;
import java.util.Scanner;
public class Q17 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int evenSum = 0, oddSum = 0;
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            if (num % 2 == 0)
                evenSum += num;
            else
                oddSum += num;
        }
        System.out.println(evenSum);
        System.out.println(oddSum);
	}

}
