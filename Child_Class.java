package inheritance;

public class Child_Class extends Base_Class {
	public void mul() {
		System.out.println("Multiplication is 250");
		
	}
	public void div() {
		System.out.println("Division is 100");
		
	}
	public static void main(String[] args) {
		Child_Class obj = new Child_Class();
		obj.add();
		obj.subs();
		obj.mul();
		obj.div();
		System.out.println("=====");
		Base_Class a = new Base_Class();
		a.add();
		a.subs();
		System.out.println("=====");
		

	}

}
