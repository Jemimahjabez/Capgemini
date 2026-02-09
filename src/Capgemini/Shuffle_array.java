package Capgemini;
import java.util.*;
public class Shuffle_array {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter n: ");
		int n=sc.nextInt();
		Integer[] arr=new Integer[n];
		for (int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		List<Integer> list=Arrays.asList(arr);
		Collections.shuffle(list);
		System.out.print(list);
		
	}

}
