package Day_36_static_method_in_Interface;

interface ITransaction {
	
	public static final int  MAX_TRANS = 1000; 
	
	double creditTrans(int amount);
	
	double debitTrans(int amount);
	
	public static void welcomeMsg() {
		
		System.out.println("Welcome in our IDBI ATM ");
		
	}
	
	public static void thankUmsg() {
		
		System.out.println("Thank you for Using IDBI ATM Machine ");
	}
	
	
	

}
