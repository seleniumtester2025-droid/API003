package demoPackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class ParentClass
{
	
	
	void add() throws NumberFormatException, IOException {
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		System.out.println("Enter zip code:");
		int zipCode = Integer.parseInt(br.readLine().trim());
	}

}

public class OverLoadingDemo extends ParentClass{

	static int add(int a, int b) {
		
		return a+b;
	}	
	
	
	
	public static void main(String[] args) throws NumberFormatException, IOException {
	
		OverLoadingDemo old = new OverLoadingDemo();
		old.add();
	}
}
