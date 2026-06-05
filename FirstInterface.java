package interfaceinjava;

interface FirstInterface {
	public void myMethod();

}
interface SecondInterface {
	public void myNewMethod();

}
class DemoClass implements FirstInterface, SecondInterface {
	public void myMethod() {
		System.out.println("Enter text: ");
	}
	public void myNewMethod() {
		System.out.println("Enter text: ");
	}	
}