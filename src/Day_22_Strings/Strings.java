package Day_22_Strings;

public class Strings {

	public static void main(String args[]) {
		
		String firstName="Rohit";// Obj created in SCP --> firstName's address (xyz321)
		String lastName="Rohit"; // Obj with content "Kodewala" is pointing the same address (xyz321)
		//it's helping in memory optimization
		//example of ordering something in which city name is same from the a partivular are
		//so every object creation use that city name when object create if that name is present in string contact pool
		
		System.out.println(firstName==lastName);
//		
//		String s1 = new String("java");
//		String s2 = new String("java");
//		System.out.println(s1==s2);
	}
	
	
}
