package Task;

public class Exception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int d=0;
		try {
		int a=42/d;
		String s="Null";
		}
		/*catch(ArithmeticException e){
			System.out.println("it will create exception"+e.getMessage());
		}*/
		catch (NullPointerException e) {
			System.out.println("it will create exception");
		}
		catch(Exception e) {
			System.out.println("hi");
		}
		
		finally {
			System.out.println("it will create exception");

		}

	}

}
