package Capgemini;

import java.util.*;

public class Reverse_match {

	public static void main(String[] args) {
		List<Integer> l1=Arrays.asList(1,2,3,4);
		List<Integer> l2=Arrays.asList(4,3,2,1);
		
		Collections.reverse(l1);
		if (l1.equals(l2)) {
			System.out.print("l1 and l2 are  equal");
		}else {
			System.out.println("l1 and l2 are not equal");
		}
	}
}