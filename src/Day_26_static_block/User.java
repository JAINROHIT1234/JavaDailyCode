package Day_26_static_block;

public class User {

	String userName;
	String userId;
	String mobileNumber;
	// Static block only execute once it does not matter how many time object create
	// It invokes when class start loading but only one time
	// Purpose : If we want something constant before object creation so we use it
	static {

		System.out.println("I am inside the static block\n");

	}

	public User(String userName, String userId, String mobileNumber) {

		super();
		this.userName = userName;
		this.userId = userId;
		this.mobileNumber = mobileNumber;

	}

}
