package Day_26_static_block;

public class UserDriver {

	public static void main(String[] args) {
		System.out.println("UserDriver.main()  Start");
		User u1 = new User("Rohit","1452jh","526314789");
		System.out.println("Name :" + u1.userName);
		User u2 = new User("Rohit","1452jh","526314789");
		System.out.println("Name :" + u2.userName);
		User u3 = new User("Rohit","1452jh","526314789");
		System.out.println("Name :" + u3.userName);
        System.out.println("UserDriver.main() End");
	}

}
