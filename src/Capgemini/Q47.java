package Capgemini;

public class Q47 {

	public static void main(String[] args) {
		String str = "abcdefgh";
        int n = 4;

        int len = str.length();

        if (len % n != 0) {
            System.out.println("cannot be divided into equal parts");
            return;
        }

        int partSize = len / n;

        for (int i = 0; i < len; i += partSize) {
            System.out.println(str.substring(i, i + partSize));
        }

	}

}
