package Day_50_Set_Collection;

public class Driver {

	public static void main(String[] args) {

//
//		String city = "Chennai"; //  -1887669656 --> apply some Formula --> 9th index (That same object always get this index no matter how many times you print )
//		String city2 = "Chennai";
//		
//		String name = "Rohit";
//		
//		int hash1 = city.hashCode();
//		int hash2 = city2.hashCode();
//		
//		System.out.println(hash1);
//		System.out.println(hash2);
//		
//		Person p1 = new Person();
//		Person p2 = new Person();
//		Person p3 = new Person("Rohit");
//		
//		System.out.println(p1.hashCode());
//		System.out.println(p2.hashCode());
//		
//		System.out.println(name.hashCode());
//		System.out.println(p3.hashCode());
		
		StringBuffer s1 = new StringBuffer("Rohit");
		StringBuffer s2 = new StringBuffer("Rohit");
		
		System.out.println(s1.equals(s2));
	}

}
