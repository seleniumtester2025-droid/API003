package demoPackage;

public class Employee {

	int empId;
	String empName;
	float salary;
	
	public Employee(int empId, String empName, float salary){
		
		this.empId=empId;
		this.empName=empName;
		this.salary=salary;
	}
		
	void showEmpDetails() {
		System.out.println(empId+" "+empName+" "+salary);
	}
}
