package Day_37_Types_of_Interface;

public class MainOpenAccount {

	public static void main(String[] args) {
		
		ZeroAccount zeroAcc = (name,add,bal) -> {
			
			System.out.println("MainOpenAccount.main()");
			
			return "Open account SuccessFully";
		};
		
		String detail = zeroAcc.openAccount("RohitJain","Btm Banglore",100000);
		System.out.println(detail);

	}

}
