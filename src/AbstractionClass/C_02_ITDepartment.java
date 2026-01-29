package AbstractionClass;

public abstract class C_02_ITDepartment implements C_01_Employee{
	
	public abstract void dept();
	
	public abstract void salary();
	
	@Override
	public void setUp() {
		System.out.println("Setup: HP Desktop setup and Additional Money needed ");
	}
	
	@Override
	public void support() {
		System.out.println("Support: ReliSource IT, HelpDesk");
	}
}
