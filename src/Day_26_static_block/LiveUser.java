package Day_26_static_block;

public class LiveUser {

	String userId;
	String userName;
	String type;
	public static int LiveUserCount = 0; //static variable to share with every object 

	public LiveUser(String userId, String userName, String type) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.type = type;
	}

	public LiveUser(String userName, String type) {
		super();
		this.userName = userName;
		this.type = type;
	}

	public LiveUser() {
		super();
	}
	
	// LiveUserCount will increment after calling each constructor and increment by one in this way 
	//we can find liveuser.
	//IIB

	{
		LiveUserCount = LiveUserCount + 1;
	}

}
