package abstractclassinjava;

public abstract class C2_ITDepartment implements C1_Employee{
	public abstract void dept();
	public abstract void Salary();
	@Override
	public void SetUp() {
		System.out.println("Setup: DELL Desktop Setup and Additional Monitor");
	}
	@Override
	public void support() {
		System.out.println("Support: Relisource IT, Helpdesk");
	}
}
