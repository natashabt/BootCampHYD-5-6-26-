package exceptionhandlingDemo;

public class UncheckedException_TryCatchFinally {

	public static void main(String[] args) {
		try {
			int x = 10/0;
			System.out.println("Division result is :" + x);
		}
		catch(ArithmeticException e) {
			System.out.println("Something went wrong, Please check the exception: " + e.getMessage());
		}
		finally {
			System.out.println("This is Fianlly block");
		}
	}
}
