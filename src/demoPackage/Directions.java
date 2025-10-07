package demoPackage;



class TempClass
{
	
	enum Directions {
		
		NORTH, EAST, WEST, SOUTH
	}
	
	public static void main(String[] args) {
		
		System.out.println(Directions.EAST);
		
		for(Directions d : Directions.values()) {
			System.out.println(d);
		}
		
	}
}