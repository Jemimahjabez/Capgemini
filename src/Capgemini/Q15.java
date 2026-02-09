package Capgemini;
import java.util.*;
public class Q15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        String num = sc.nextLine();

        char[] digits = num.toCharArray();
        Arrays.sort(digits);

        System.out.println(new String(digits));
	}

}
