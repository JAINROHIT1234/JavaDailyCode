package Day_26_static_block;

class AccountMngmt {

	public AccountMngmt() {

		System.out.println("Here is the Super class");
	}

}

public class Instance_init_Block extends AccountMngmt {

	String accountNumber;
	
	static {
		
		System.out.println("Instance_init_Block.Account.enclosing_method() Static wali ");
	}
	
	// Constructor call


	{
		System.out.println("Account IIB executed after instance wali");
	}

	
	public Instance_init_Block(String accountNumber) {

		super();
		// After this Instance init block execute
		System.out.println("Instance_init_Block.Instance_init_Block() Started ");
		this.accountNumber = accountNumber;
		System.out.println("Instance_init_Block.Instance_init_Block() Ended ");
	}

}
