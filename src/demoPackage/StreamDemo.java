package demoPackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo {

	public static void main(String[] args) {
		
		ArrayList<String> names = new ArrayList<>();
		
		names.add("Dhoni");
		names.add("Virat");
		names.add("Rohith");
		names.add("Ricky");
		names.add("Ramesh");
		
		List<String> result = names.stream()
		.filter(n -> n.startsWith("R"))
		.map(n -> n.toUpperCase())
		.sorted()
		//.forEach(System.out::println);
		.collect(Collectors.toList());
		
		System.out.println(result);
		
		
		ArrayList<Integer> numbers = new ArrayList<>();
		
		numbers.add(1);
		numbers.add(3);
		numbers.add(4);
		numbers.add(2);
		numbers.add(7);
		numbers.add(6);
		numbers.add(8);
		
		int sum = numbers.stream()
				//.filter(n -> n % 2 != 0)
				.reduce(0, Integer::sum);
		
		System.out.println(sum);

	}
}
