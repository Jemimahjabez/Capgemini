package Capgemini;
import java.util.Scanner;
public class Q28 {
	static int fact(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++)
            f *= i;
        return f;
    }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num, sum = 0;

        while (num > 0) {
            int d = num % 10;
            sum += fact(d);
            num /= 10;
        }

        if (sum == temp)
            System.out.println("Strong Number");
        else
            System.out.println("Not a Strong Number");
	}

}
