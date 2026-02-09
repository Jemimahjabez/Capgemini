package Task;

public class StringImmutability {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuilder status = new StringBuilder();

        for (int i = 1; i <= 10000; i++) {
            status.append("Updated ");
        }

        String finalStatus = status.toString();

        System.out.println("Status length: " + finalStatus.length());

	}

}
/*String Immutability Scenario (Conceptual – Very Important)
Scenario:
A system updates a status message multiple times in a loop using strings.
Question Focus:
What performance issue can occur and how can it be optimized?
Explanation:
Since strings are immutable, repeated updates create many new objects, causing memory and performance issues. Using mutable alternatives improves efficiency.
Input:
Status updated 10,000 times
Output:
High memory usage if immutable strings are used*/