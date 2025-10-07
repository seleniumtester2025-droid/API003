package demoPackage;

abstract class Manager2
{
	int eId=1001;
	String eName="Dhoni";
	
	abstract void showMagerDetails();
	
	void showManagerDetails2() {
		System.out.println(eId+" "+eName);
	}
}


public class ChildClass2 extends Manager2{

	void showMagerDetails() {
		System.out.println(eId);
		System.out.println(eName);
	}
	
	
	public static void main(String[] args) {
				
		Manager2 m = new ChildClass2();
		
		m.showMagerDetails();
		m.showManagerDetails2();
		
	}

}
