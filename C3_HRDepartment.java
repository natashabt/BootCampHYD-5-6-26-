package abstractclassinjava;

public class C3_HRDepartment extends C2_ITDepartment{
	@Override
	public void dept() {
		System.out.println("Dept: Engineering, IT");
		}
	@Override
	public void Salary(){
		System.out.println("Salary: This is the Salary Block");
		}
	public void bonus(){
		System.out.println("Bonus: This is the bonus Block");
		}

	public static void main(String[] args) {
		C3_HRDepartment obj = new C3_HRDepartment();
		obj.dept();
		obj.Salary();
		obj.SetUp();
		obj.support();
		obj.bonus();
		System.out.println("========================================");
		C2_ITDepartment obj1 = new C3_HRDepartment();
		obj1.dept();
		obj1.Salary();
	}
}
