package Capgemini;

public class Q42 {

	public static void main(String[] args) {
		String str = "edited";
        String firstTwo = str.substring(0, 2);
        String lastTwo = str.substring(str.length() - 2);

        if (firstTwo.equals(lastTwo)) {
            System.out.println("match");
        } else {
            System.out.println("not match");
        }

	}

}
