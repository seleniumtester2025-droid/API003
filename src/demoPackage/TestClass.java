package demoPackage;

class Empl{
	String name;
	int age;
	
	Empl(String name, int age){
		this.name = name;
		this.age = age;
	}
}



public class TestClass {

	void Greet(Empl e) {
		System.out.println("Hello "+e.name+" you are "+e.age+" years old");
	}
	
	int add(int x, int y) {
		return x+y;
	}

	void printMyArray(int[] numbers) {
		for(int num:numbers) {
			System.out.print(num+" ");
		}
	}
	
	
	public static void main(String[] args) {
			
		TestClass tc = new TestClass();
		Empl e1 = new Empl("Karan", 21);
		
		int[] myArray = {10,30,20,40,50};
		
		tc.Greet(e1);
		
		int result = tc.add(4, 6);
		System.out.println(result);
		
		tc.printMyArray(myArray);

	}

}
