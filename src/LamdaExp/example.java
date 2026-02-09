package LamdaExp;

public class example {

	public static void main(String[] args) {
		//Predicate
		//Supplier
		//Runnable
		// TODO Auto-generated method stub
		/*MaxFinder find=(n1,n2)->n1>n2?n1:n2;
		int res=find.max(35,45);
		System.out.println(res);*/
		MathOperation addition=(a,b)->a+b;
		MathOperation substraction=(a,b)->a+b;
		int a=9;
		int b=10;
		System.out.println(addition);
		System.out.println(substraction);

	}

}
