package Day_37_Types_of_Interface;

public interface AccountMngt {
	
	
	void closeAccount();
	
	default void  withdrawMoney() {
		
		
	}
	

}
