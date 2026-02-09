package Capgemini;

public class Q40 {

	public static void main(String[] args) {
		int[] arr = {10, 45, 23, 89, 67};

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }

        System.out.println("Greatest Pair: " + max1 + " and " + max2);

	}

}
