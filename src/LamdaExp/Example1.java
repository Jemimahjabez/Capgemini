package LamdaExp;
import java.util.*;
public class Example1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> num=new ArrayList<>();
		num.add(10);
		num.add(-10);
		num.add(20);
		num.add(-15);
		num.add(100);
		num.removeIf(n->n<0);
		System.out.println(num);

	}

}
/*Create a list of integers that contains both positive and negative numbers. 
 * Use the removeIf() method combined with a lambda expression to remove all negative numbers from the list. After the removal,
 *  print the updated list to show that only the positive values remain. Avoid using any streams; rely only on the lambda inside removeIf().*/
 */