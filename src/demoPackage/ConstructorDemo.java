package demoPackage;

public class ConstructorDemo {

	public ConstructorDemo() {
		
		System.out.println("I am a default constructor");
	}
	
	
	public ConstructorDemo(int a, int b) {
		this();
		System.out.println(a+b);
	}
	
	public ConstructorDemo(int x, int y, int z) {
		System.out.println(x+y+z);
	}
	
	public static void main(String[] args) {
		
		ConstructorDemo cd = new ConstructorDemo(200, 300, 400);
		

	}

}
