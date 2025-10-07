package demoPackage;

public class Manager extends Employee{

	float bonus;
	
	public Manager(int empId, String empName, float salary, float bonus) {
		super(empId, empName, salary);
		this.bonus = bonus;
	}
	
	public void showBonus() {
		super.showEmpDetails();
		System.out.println(bonus);
	}
	
	public static void main(String[] args) {
		
		Manager m = new Manager(100, "Dhoni", 100000f, 5000f);
		
		Manager m2 = m;
		
		m2.showBonus();
		
	}
}
