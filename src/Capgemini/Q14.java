package Capgemini;
import java.util.*;
public class Q14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        char[] ch = s.toCharArray();
        Arrays.sort(ch);

        System.out.println(new String(ch));
	}

}
