package demoPackage;

interface College
{
	int n=10;
	void showCollegeName();
}


interface Professor{
	
	  default void showProfessorName(){
			System.out.println("I am a normal method."); 
		}
	
}



public class ChildClass implements College, Professor {

	public void showCollegeName() {
		System.out.println("Presidency Collge.");
		System.out.println(n);
	}
	
	
	
	
	public static void main(String[] args) {
		
		College c = new ChildClass();
		Professor p = new ChildClass();
		
		c.showCollegeName();
		p.showProfessorName();
		
	
	}

}
