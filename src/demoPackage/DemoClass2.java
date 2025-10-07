package demoPackage;

class Emp{
	String empName;
	int age;
	
	public Emp(String empName, int age) {
		this.empName=empName;
		this.age=age;
	}
}

public class DemoClass2 {

	public void showEmpDetails(Emp e) {
		System.out.println("Hello "+e.empName+" you are "+e.age+" years old"); 
	}
	
	public void pringMyArray(int[] numbers) {
		for(int num:numbers) {
			System.out.print(num+" ");
		}
	}
		public void greet(String[] names) {
			for(String name:names) {
				System.out.print("Hello "+name+" ");
			}
		}
	
	
	
	public static void main(String[] args) {
		
		int myArray[] = {10,20,40,30};

		DemoClass2 dc = new DemoClass2();
		dc.pringMyArray(myArray);
	
	
	String[] nameList = {"Dhoni", "Virat", "Rohith"};
	dc.greet(nameList);
	Emp ob1 = new Emp("Virat", 32);
	
	dc.showEmpDetails(ob1);
	
	}
}
