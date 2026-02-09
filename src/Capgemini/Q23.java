package Capgemini;
import java.util.*;
public class Q23 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
//sort array 
		System.out.println("Enter n1:");
		int n1 = sc.nextInt();
        int[] arr = new int[n1];
        for (int i = 0; i < n1; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n1 - 1; i++) {
            for (int j = 0; j < n1 - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.print("Sorted array: ");
        for (int x : arr)
            System.out.print(x + " ");
        System.out.println();
        //copy the array ele 
        System.out.println("Enter n2:");
        int n2 = sc.nextInt();
        int[] arr1 = new int[n2];
        int[] arr2 = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr1[i] = sc.nextInt();
            arr2[i] = arr1[i];
        }
        System.out.print("Copied array: ");
        for (int x : arr2)
            System.out.print(x + " ");
	}

}
