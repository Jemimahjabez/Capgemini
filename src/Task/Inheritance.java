package Task;
import java.util.*;
class User{
	
	void login() {
		System.out.println("Login Successful");
	}
	void logout() {
		System.out.println("Logout successful");
	}
	void updateprofile() {
		System.out.println("Updated");
	}
}
class Student extends User{
	void regcourse(int count) {
		System.out.println("Cources registered successfully");
	}
	void viewGrades() {
		System.out.println("Grades displayed");
	}
	void payfee() {
		System.out.println("fee paid successfully");
	}
}
class Teachstaff extends User{
	void uploadmarks() {
		System.out.println("marks uploded successfully");
	}
	void createassignments() {
		System.out.println("Assignments created successfully");
	}
	void takeattendence() {
		System.out.println("attendence taken successfully");
		
	}
}
class Nonteachstaff extends User{
	void managePayroll() {
        System.out.println("Payroll managed");
    }

    void approveLeave() {
        System.out.println("Leave approved successfully");
    }

    void maintainRecords() {
        System.out.println("Records maintained");
    }
}

public class Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of courses to register:");
        int courses = sc.nextInt();

        Student s = new Student();
        s.login();
        s.regcourse(courses);
        s.logout();

        System.out.println("Do you want to upload marks? (1 for Yes):");
        int upload = sc.nextInt();

        Teachstaff t = new Teachstaff();
        t.login();
        if (upload == 1) {
            t.uploadmarks();
        }
        t.logout();

        System.out.println("Do you want to approve leave? (1 for Yes):");
        int approve = sc.nextInt();

        Nonteachstaff  n = new Nonteachstaff ();
        n.login();
        if (approve == 1) {
            n.approveLeave();
        }
        n.logout();
	}

}
/*Inheritance – Complex Scenario
Scenario:
A university system manages different types of users: Students, Teaching Staff, and Non-Teaching Staff. All users share common details, but each type has additional responsibilities and behaviors.
Explanation:
Inheritance is used to define a common user structure and extend it for specific user types. Common information is shared, while each user type has specialized methods.
This design supports hierarchical classification, scalability, and clean separation of responsibilities.
Common Methods (Inherited):
Login
Logout
Update Profile
Specialized Methods:
Student:
Register for Course
View Grades
Pay Fees
Teaching Staff:
Upload Marks
Create Assignments
Take Attendance
Non-Teaching Staff:
Manage Payroll
Approve Leave
Maintain Records
Input:
Student registers for 3 courses
Teaching staff uploads marks
Non-teaching staff approves leave
Output:
Courses successfully registered
Marks uploaded successfully
Leave approved successfully*/