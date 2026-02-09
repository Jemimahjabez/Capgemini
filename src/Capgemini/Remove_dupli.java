package Capgemini;
import java.util.*;
public class Remove_dupli {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter n");
		int n=sc.nextInt();
		List<Integer> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			list.add(sc.nextInt());
		}
		Set<Integer> set=new HashSet<>(list);
		System.out.print(set);
	}

}
