package Capgemini;
import java.util.Scanner;
public class Q24 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Even numbers: ");
        for (int x : arr) {
            if (x % 2 == 0)
                System.out.print(x + " ");
        }

        System.out.print("\nOdd numbers: ");
        for (int x : arr) {
            if (x % 2 != 0)
                System.out.print(x + " ");
        }
	}

}
