package demoPackage;

import java.util.Hashtable;
import java.util.Map.Entry;

public class HMDemo {

	public static void main(String[] args) {
		Hashtable<Integer, String> hm = new Hashtable<>();
		
		hm.put(1001, "Dhoni");
		hm.put(1002, "Virat");
		
		//hm.put(null, "Ricky");
		//hm.put(null, "Rohith");
		//hm.put(1003, null);
		//hm.put(1004, null);
		
		for(Entry<Integer, String> e : hm.entrySet()) {
				
			System.out.println(e.getKey()+" "+e.getValue());
		}
	}

}
