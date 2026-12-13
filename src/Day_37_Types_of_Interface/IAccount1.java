package Day_37_Types_of_Interface;



//Now because we extends AccountMngt so its no more Functional Interface 
//Now Two methods in IAccount
//@FunctionalInterface (NO more Functional Interface Now)
public interface IAccount1 extends AccountMngt{
	
	void openAccount();
	
	default void  depositMoney() {
		
		
	}
	
	

}
