package Day_6;

public class CountingObject {
	
	String userName;
	String address;
	int age ;
	static int count;
	
	CountingObject(){
		count++;
	}
	
	
	void totalObject() {
	System.out.println("Total Object : " + count);	
	
	}
	
	public static void main(String args[]) {
		
		CountingObject co = new CountingObject();
		CountingObject co2 = new CountingObject();
		CountingObject co3 = new CountingObject();
		CountingObject co4 = new CountingObject();
	    co.totalObject();
	}

}
