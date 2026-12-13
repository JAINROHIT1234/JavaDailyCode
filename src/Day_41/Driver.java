package Day_41;

class Account {

}

public class Driver {

	public static void main(String[] args) {

		System.out.println("Driver.main()");

		String name = args[0];
	
		//If we give String instead of integer in input  (NumberFormatException) 
      //All Exception which came in Console are Classes.
		
		int marks = Integer.parseInt(args[1]);
		
		String tempAddress = args[2]; //ArrayIndexOutOfBound Exception give 

		System.out.println(name);
		System.out.println(marks);
		System.out.println(tempAddress);

		int amount = 100;
		int part = 0;
		int total = amount / 10;
		System.out.println(total);   // ArithematicException

//		Account acc = new Account();
//
//		System.out.println(acc);
		
//		String address = null;       //NullPointerException
		
		String address = "LapataGanj" ;

		System.out.println("LengthOfaddress : " + address.length());
		
		
		
		
		
	}

}
