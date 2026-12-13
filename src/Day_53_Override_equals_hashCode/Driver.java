package Day_53_Override_equals_hashCode;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {
		
		Customer c1 = new Customer("Rohit","Jain","Rj@gmail.com");
		Customer c2 = new Customer("Harsh","Kumar","Hk@gmail.com");
		Customer c3 = new Customer("Ravi","Kishan","Rv@gmailcom");
		Customer c4 = new Customer("Rohit","Jain","Rj@gmail.com");
		
		HashSet<Customer> set = new HashSet<Customer>();
		
		 set.add(c1);
		 set.add(c2);
		 set.add(c3);
		 set.add(c4);
		 
		 System.out.println(set.size());
		
		
		
	}

}
