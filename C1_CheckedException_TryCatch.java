package exceptionhandlingDemo;

public class C1_CheckedException_TryCatch {
	int x = 10/0;
	public void m1() {
		System.out.println("Value of X = " + x);
	}
	public static void main(String[] args) {
		C1_CheckedException_TryCatch obj = new C1_CheckedException_TryCatch();
		obj.m1();
		try {
			Thread.sleep(1000);
		}
		catch(InterruptedException e){
			e.printStackTrace();
		}
	}
}
