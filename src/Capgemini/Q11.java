package Capgemini;
import java.util.*;
public class Q11 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        String result = "";
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (s2.indexOf(c) == -1) {
                result += c;
            }
        }
        System.out.println(result);
	}

}
