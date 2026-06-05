package exceptionhandlingDemo;

public class C2_CheckedException_ThrowsDeclaration {
	int x = 143;
	public void m1() {
		System.out.println("Value of X = " + x);
	}
	public static void main(String[] args) throws Exception{
		C2_CheckedException_ThrowsDeclaration obj = new C2_CheckedException_ThrowsDeclaration();
		obj.m1();
		Thread.sleep(10000);
	}}
