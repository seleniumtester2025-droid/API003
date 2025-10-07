package demoPackage;

public class SwitchDemo {

	public static void main(String[] args) {
		
		int marks=80;
		
			
		switch(marks) {
		case 70,80,90 -> System.out.println("Green");
			
		case 60 -> 	System.out.println("Amber");
		
		case 50 -> 	System.out.println("Red");
	
		}
	}

}
