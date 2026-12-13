package Day_37_Types_of_Interface;

public class LambdaDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Only works when we have Single abstract method in interface
		//If we have more than 1 and do this then compiler get Confused
		
		IAccount account = () -> {
			
			System.out.println("Openning Account....");
			
		};

		account.openAccount();
		
	}

}
