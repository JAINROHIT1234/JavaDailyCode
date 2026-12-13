package Day_26_static_block;

public class LiveMain {

	public static void main(String[] args) {
		
		LiveUser u1 = new LiveUser("US7485", "Rohit", "Paid");
		LiveUser u2 = new LiveUser("US7485", "Rohit", "Paid");
		LiveUser u3 = new LiveUser("US7485", "Rohit", "Paid");
		LiveUser u4 = new LiveUser("US7485", "Rohit", "Paid");
		LiveUser u5 = new LiveUser("Rohit", "guest");
		LiveUser u6 = new LiveUser("Rohit", "guest");
		LiveUser u7 = new LiveUser("Rohit", "guest");
		LiveUser u8 = new LiveUser();
		
		
		System.out.println("Total Number of Live User are : " + LiveUser.LiveUserCount);

	}

}
