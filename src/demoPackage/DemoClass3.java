package demoPackage;

import java.util.Scanner;
import java.util.TreeSet;

public class DemoClass3 {

	public static void main(String[] args) {
		
		TreeSet<String> names = new TreeSet<>();
		
		names.add("Dhoni");
		names.add("Virat");
		names.add("Rohith");
		names.add("Dhoni");
		names.add("Ricky");
		names.add("Rahul");
		//names.clear();
		
		
		names.stream()
		.filter(name -> name.startsWith("R"))
		.map(name -> name.toLowerCase())
		.forEach(System.out::println);
		
		
//		Scanner sc =new Scanner(System.in);
//		System.out.print("Enter name:");
//		String name = sc.next();
		
		//System.out.println(names.remove(3));
		
		
		//System.out.println(names.isEmpty());
		
//		if(names.contains(name)) {
//			System.out.println("Available");
//		}else {
//			System.out.println("Not available");
//		}
		//System.out.println(names);
	}

}
