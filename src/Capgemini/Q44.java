package Capgemini;
import java.util.*;
public class Q44 {

	public static void main(String[] args) {
		int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {4, 3, 2, 1};
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        boolean same = true;

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                same = false;
                break;
            }
        }

        if (same)
            System.out.println("same elements");
        else
            System.out.println("not same elements");

	}

}
