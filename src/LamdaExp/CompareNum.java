package LamdaExp;
@FunctionalInterface
interface Compare{
	boolean compare(int a,int b);
}
public class CompareNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Compare r=(a,b)->a>b;
		System.out.println(r.compare(9,10));
		System.out.println(r.compare(2,5));
		System.out.println(r.compare(7,1));

	}

}
