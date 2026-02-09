package Capgemini;

public class Q51 {

	public static void main(String[] args) {
		int n = 3;

        for (int i = 0; i < n; i++) {
            char ch = 'A';

            for (int s = i; s < n - 1; s++)
                System.out.print(" ");

            for (int j = 0; j <= i; j++)
                System.out.print(ch++);

            ch -= 2;

            for (int j = 0; j < i; j++)
                System.out.print(ch--);

            System.out.println();
        }

	}

}
