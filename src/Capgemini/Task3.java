package Capgemini;
import java.util.*;
public class Task3 {
	static boolean Patterns(String window, String[] patterns) {
        for (String p : patterns) {
            if (!window.contains(p)) {
                return false;
            }
        }
        return true;
    }
	static String shortestWindow(String s, String[] patterns) {
        String result = "";
        int minLength = Integer.MAX_VALUE;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                String window = s.substring(i, j);

                if (Patterns(window, patterns)) {
                    if (window.length() < minLength) {
                        minLength = window.length();
                        result = window;
                    }
                }
            }
        }

        return result.isEmpty() ? "-1" : result;
    }

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter S: ");
        String s = sc.nextLine();

        System.out.print("Enter number of patterns: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[] patterns = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter pattern " + (i + 1) + ": ");
            patterns[i] = sc.nextLine();
        }

        String answer = shortestWindow(s, patterns);
        System.out.println("Shortest window: " + answer);
	}

}
