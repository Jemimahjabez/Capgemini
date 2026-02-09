package Task;
import java.util.*;
abstract class Customer{
	abstract void calculateDiscount(double amount);
	abstract void validateCoupon(boolean coupon);
	void applyFinalPrice() {
		System.out.println("Final payable amount");
	}
}
class RegularCustomer extends Customer{
	void calculateDiscount(double amount) {
		System.out.println("Regular discount applied");
	}
	void validateCoupon(boolean coupon) {
		if(coupon) {
			System.out.println("Coupon discount applied");
		}
	}
}
class PremiumCustomer extends Customer{
	void calculateDiscount(double amount) {
        System.out.println("Premium discount applied");
	}
    void validateCoupon(boolean coupon) {
        if (coupon) {
            System.out.println("Additional coupon discount applied");
        }
    }
}
class CorporateCustomer extends Customer {
    void calculateDiscount(double amount) {
        System.out.println("Corporate discount applied");
    }

    void validateCoupon(boolean coupon) {
        if (coupon) {
            System.out.println("Corporate coupon discount applied");
        }
    }
}
public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter customer type (Regular / Premium / Corporate):");
	        String type = sc.nextLine();
	        
	        System.out.println("Enter order amount: ");
	        double amount=sc.nextDouble();
	        
	        System.out.println("apply coupon?(true/false):");
	        boolean coupon=sc.nextBoolean();
	        
	        Customer customer;

	        if (type.equalsIgnoreCase("Premium")) {
	            customer = new PremiumCustomer();
	        } else if (type.equalsIgnoreCase("Corporate")) {
	            customer = new CorporateCustomer();
	        } else {
	            customer = new RegularCustomer();
	        }
	        customer.calculateDiscount(amount);
	        customer.validateCoupon(coupon);
	        customer.applyFinalPrice();
	}

}
/*Polymorphism – Complex Scenario
Scenario:
An e-commerce application applies different discount strategies based on customer type such as Regular, Premium, and Corporate customers. The discount calculation method is the same but behaves differently.
Explanation:
Polymorphism allows a single discount operation to work differently based on the actual customer type at runtime. The system uses a common interface for discount calculation while allowing different implementations.
This supports dynamic behavior, easy extension, and clean business logic separation.
Methods (Conceptual):
Calculate Discount
Validate Coupon
Apply Final Price
Input:
Customer Type = Premium
Order Amount = ₹10,000
Coupon Applied = YES
Output:
Premium discount applied
Additional coupon discount applied
Final payable amount calculated and shown*/