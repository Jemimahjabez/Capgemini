package Task;
import java.util.*;
public class StringParsing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] sp=s.split("\\|");
		
		for(String s1:sp) {
			String[] keyVal=s1.split("-");
			String key=keyVal[0];
			String val=keyVal[1];
			
			if(key.equalsIgnoreCase("ORDERID")) {
				System.out.println("ORDER ID="+val);
			}else if(key.equalsIgnoreCase("PRODUCT")){
				System.out.println("PRODUCT="+val);			
			}else if(key.equalsIgnoreCase("PRICE")) {
				System.out.println("PRICE="+val);	
			}
		}

	}

}
/* String Parsing Scenario
Scenario:
An online order system receives order details in a single string format:
ORDERID-123|PRODUCT-Mobile|PRICE-15000
Question Focus:
How will you extract order ID, product name, and price from this string?
Explanation:
String splitting and parsing techniques are used to break a complex string into meaningful parts for processing.
Input:
Order String = ORDERID-123|PRODUCT-Mobile|PRICE-15000
Output:
Order ID = 123
Product = Mobile
Price = 15000*/