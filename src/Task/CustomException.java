package Task;
import java.util.*;

class InvalidInputException extends Exception {
    InvalidInputException(String message) {
        super(message);
    }
}

class DataNotFoundException extends Exception {
    DataNotFoundException(String message) {
        super(message);
    }
}

public class CustomException {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> items = new HashMap<>();

        try {
            System.out.println("Enter Item id:");
            String idInput = sc.nextLine();

            int id;
            try {
                id = Integer.parseInt(idInput);
            } catch (NumberFormatException e) {
                throw new InvalidInputException("Item ID must be a number");
            }

            System.out.println("Enter Item Name:");
            String name = sc.nextLine();

            if (name.isEmpty()) {
                throw new InvalidInputException("Item name cannot be empty");
            }

            items.put(id, name);
            System.out.println("Item added successfully");

            System.out.print("Enter Item ID to search: ");
            int searchId = sc.nextInt();

            if (!items.containsKey(searchId)) {
                throw new DataNotFoundException("Item not found with ID: " + searchId);
            }

            System.out.println("Item Found: " + items.get(searchId));

        } catch (InvalidInputException e) {
            System.out.println("Input Error: " + e.getMessage());
        } catch (DataNotFoundException e) {
            System.out.println("Search Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error occurred");
        }
    }
}
