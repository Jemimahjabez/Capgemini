package Capgemini;

public class Q39 {

	public static void main(String[] args) {
		String str = "hello world";
        String[] words = str.split(" ");

        String result = "";

        for (String word : words) {
            if (word.length() == 1) {
                result += word.toUpperCase() + " ";
            } else {
                String newWord =
                        Character.toUpperCase(word.charAt(0)) +
                        word.substring(1, word.length() - 1) +
                        Character.toUpperCase(word.charAt(word.length() - 1));
                result += newWord + " ";
            }
        }

        System.out.println(result.trim());

	}

}
