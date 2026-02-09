package LamdaExp;
import java.util.*;
public class SortNames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> names = new ArrayList<>();
		names.add("Jemimah");
		names.add("Rohit");
		names.add("Canny");
		names.add("Ravi");
		names.add("John");
		names.add("Bob");
		System.out.println("names");
		Collections.sort(names,(a,b)->a.compareTo(b));
		System.out.print(names);

	}

}
/*Create a program where you have a list of names stored in an ArrayList.
 *  Your task is to sort the names in alphabetical order using a lambda expression with the Comparator interface.
 *   The lambda should define how two strings are compared, 
 *   and you should print the list before and after sorting to show the effect of the lambda-based comparator.*/
 