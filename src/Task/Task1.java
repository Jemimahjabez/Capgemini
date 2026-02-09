package Task;

class A{
	void showA() {
		System.out.println("A");
	}
	void showA(String a) {
		System.out.println("A,a");
	}
	
}
class B {
	void showB() {
		System.out.println("B");
	}
}
class C extends A{
	void showA() {
		System.out.println("C");
		}
}

public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
