// How many times a particular character is repeated in a string
package Capgemini;
import java.util.Scanner;
public class Q7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == c) {
                    count++;
                }
            }
            System.out.print(count+" ");
        }

	}

}
