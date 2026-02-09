package Task;
import java.util.*;
abstract class Loan{
	abstract void applyLoan();
	abstract void checkEligibility(int creditScore);
	abstract void calculateEMI(double amount);
	abstract void approveLoan();
}
class HomeLoan extends Loan{
	void applyLoan() {
		System.out.println("Home lone application submitted");
	}
	void checkEligibility(int creditScore) {
		if (creditScore>=700)
			System.out.println("Eligible");
		else
			System.out.println("Not Eligible");
	}
	void calculateEMI(double amount) {
		System.out.println("EMI calcuated");
	}
	void approveLoan() {
		System.out.println("Loan approved ");
	}
}

public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter loan amount");
		double amount=sc.nextDouble();
		
		System.out.println("Enter credit score");
		int creditScore=sc.nextInt();
		
		Loan loan=new HomeLoan();
		loan.applyLoan();
		loan.checkEligibility(creditScore);
        loan.calculateEMI(amount);
        loan.approveLoan();
	}

}
/*Abstraction – Complex Scenario
Scenario:
An online loan processing system allows users to apply for different loan types such as Home Loan, Education Loan, and Personal Loan. Users only see a simple application process.
Explanation:
Abstraction hides complex processes like credit score checking, risk analysis, and interest rate calculation. The user only interacts with high-level operations.
This makes the system easier to use and protects sensitive financial algorithms.
Abstracted Methods (Conceptual):
Apply Loan
Check Eligibility
Calculate EMI
Approve or Reject Loan
Input:
Loan Type = Home Loan
Loan Amount = ₹20,00,000
Credit Score = 780
Output:
Eligibility check passed
EMI calculated
Loan approved*/