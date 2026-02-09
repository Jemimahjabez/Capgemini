package Task;
import java.util.*;
class DigitalWallet{
	private double balance;
	private double dailyLimit;
	private ArrayList<String> transactions=new ArrayList<>();
	
	public void addMoney(double amount) {
		balance+=amount;
		transactions.add("added "+ amount);
		
	}
	public void DailyLimit(double limit) {
		if (limit>0) {
			dailyLimit=limit;
		}
	}
	public void transferMoney(double amount) {
        if (amount > dailyLimit) {
            System.out.println("Daily limit exceeded, Transfer failed");
            transactions.add("Transfer of ₹" + amount + " failed (Daily limit exceeded)");
        } else if (amount > balance) {
            System.out.println("Insufficient balanc, Transfer failed");
            transactions.add("Transfer of " + amount + " failed (Insufficient balance)");
        } else {
            balance -= amount;
            System.out.println("Transfer successful");
            transactions.add("Transferred " + amount);
        }
    }
	public void checkBalance() {
        System.out.println("Wallet balance: " + balance);
    }

    public void viewTransactionHistory() {
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}
public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        DigitalWallet wallet = new DigitalWallet();

        System.out.println("Enter amount to add:");
        double add = sc.nextDouble();
        wallet.addMoney(add);

        System.out.println("Enter daily transaction limit:");
        double limit = sc.nextDouble();
        wallet.DailyLimit(limit);

        System.out.println("Enter amount to transfer:");
        double transfer = sc.nextDouble();
        wallet.transferMoney(transfer);

        wallet.checkBalance();
        wallet.viewTransactionHistory();

	}

}
/*Encapsulation – Complex Scenario
Scenario:
A digital wallet application stores sensitive information such as wallet balance, linked bank account, and daily transaction limit. Users should not be able to directly change these values. The system provides multiple operations like add money, transfer money, set daily limit, and view transaction history.
Explanation:
Encapsulation is used to protect sensitive wallet data by restricting direct access. All modifications happen only through controlled operations. Each operation includes validation logic, such as checking daily limits, sufficient balance, and account verification.
This ensures security, consistency, and proper business rules enforcement while preventing misuse or accidental data corruption.
Methods (Conceptual):
Add Money
Transfer Money
Set Daily Limit
Check Balance
View Transaction History
Input:
Add Money = ₹10,000
Set Daily Limit = ₹5,000
Transfer Money = ₹6,000
Output:
Daily limit exceeded → Transfer failed
Wallet balance remains unchanged
Transaction marked as failed*/