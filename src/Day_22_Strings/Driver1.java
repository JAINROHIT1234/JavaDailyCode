package Day_22_Strings;

class User{
	String firstName;
	public User(String _firstname) {		
		this.firstName= _firstname;
	}
	
}

public class Driver1 {
    public static void main(String args[]) {
    	
    	
    	String city1 = "Banglore";
    	String city2 = "Banglore";
    	String city3 = "Banglore";
    	String city4 = "Banglore";
    	String city5 = "Banglore";
    	
    	System.out.println(city1.equals(city2));
    	
    	User u1 = new User("Rohit");
    	User u2 = new User("Rohit");
    	
    	System.out.println(u1.equals(u2));
    }
}
