package Day_53_Override_equals_hashCode;

public class Customer {
	
	
	String firstName;
	String lastName;
	String emailId;
	
	public Customer(String firstName, String lastName, String emailId) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.emailId = emailId;
	}
	
	 @Override
	 public  boolean equals(Object obj) {
		 
		 Customer c = (Customer) obj;
		 return this.firstName.equals(c.firstName) && this.lastName.equals(c.lastName) && this.emailId.equals(c.emailId); 
		 
	 }
	
	 @Override
	 public int hashCode() {
		 
		 return this.firstName.hashCode() + this.lastName.hashCode() + this.emailId.hashCode();
		 
		 
	 }

}
