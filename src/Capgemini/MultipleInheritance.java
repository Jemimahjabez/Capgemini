package Capgemini;

interface A1{
	void showA();
}
interface B1{
	void showB();
}
class C implements A1,B1{
	public void showA(){
		System.out.println("A");
	}
	public void showB() {
		System.out.println("B");
	}
}
public class MultipleInheritance{
	public static void main(String args[]) {
	C obj=new C();
	obj.showA();
	obj.showB();
	}
}
