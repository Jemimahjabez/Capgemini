package Coll;
import java.util.*;
import java.util.ArrayList;
class Student {
    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
}

public class StuRecordManage {

	public static void main(String[] args) {
		   Scanner sc = new Scanner(System.in);
	        ArrayList<Student> list = new ArrayList<>();
	        while (true) {
	            System.out.println("\n1. Add Student");
	            System.out.println("2. Update Student");
	            System.out.println("3. Delete Student");
	            System.out.println("4. Display Students");
	            System.out.println("5. Exit");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter Roll No: ");
	                    int roll = sc.nextInt();
	                    sc.nextLine(); 
	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();
	                    list.add(new Student(roll, name));
	                    System.out.println("Student added");
	                    break;

	                case 2: 
	                    System.out.print("Enter Roll No to update: ");
	                    int updateRoll = sc.nextInt();
	                    sc.nextLine();
	                    boolean foundUpdate = false;
	                    for (Student s : list) {
	                        if (s.rollNo == updateRoll) {
	                            System.out.print("Enter new name: ");
	                            s.name = sc.nextLine();
	                            System.out.println("Student updated");
	                            foundUpdate = true;
	                            break;
	                        }
	                    }
	                    if (!foundUpdate) {
	                        System.out.println("Student not found");
	                    }
	                    break;

	                case 3:
	                    System.out.print("Enter Roll No to delete: ");
	                    int deleteRoll = sc.nextInt();
	                    boolean foundDelete = false;
	                    Iterator<Student> it = list.iterator();
	                    while (it.hasNext()) {
	                        Student s = it.next();
	                        if (s.rollNo == deleteRoll) {
	                            it.remove();
	                            System.out.println("Student deleted");
	                            foundDelete = true;
	                            break;
	                        }
	                    }
	                    if (!foundDelete) {
	                        System.out.println("Student not found");
	                    }
	                    break;

	                case 4: 
	                    if (list.isEmpty()) {
	                        System.out.println("No student records");
	                    } else {
	                        System.out.println("Student Records:");
	                        for (Student s : list) {
	                            System.out.println(s.rollNo + " : " + s.name);
	                        }
	                    }
	                    break;

	                case 5: 
	                    System.out.println("Exiting program");
	                    sc.close();
	                    return;
	                default:
	                    System.out.println("Invalid choice");
	            }
	        }
	}
}
/*Problem Statement:
You are developing a small Java program that allows users to enter item details and search for items by their ID. 
However, the program currently crashes whenever the user enters invalid data—such as negative values, empty strings, 
or non‑numeric IDs—or when the user tries to search for an item that does not exist. To make the program more reliable,
 you must create two custom exceptions: InvalidInputException for handling incorrect or invalid user input,
  and DataNotFoundException for handling cases where the requested item cannot be found. 
The program should catch these exceptions and display simple, user‑friendly error messages so that the application continues running smoothly.*/