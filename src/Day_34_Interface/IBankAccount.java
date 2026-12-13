package Day_34_Interface;

public interface IBankAccount {

//	by default public static final 
	int MIN_BALANCE = 1000;

	int savingAccount(int amount);

	int currentAccount(int amount);

}

class SavingAccount implements IBankAccount {

	int balance=0;

	public int savingAccount(int amount) {

		balance = balance + amount;
		
		System.out.println(balance);

		return balance;

	}

	@Override
	public int currentAccount(int amount) {

		balance = balance + amount;

		System.out.println("No Interest Provided On CA");
		
		System.out.println(balance);

		return balance;
		
		
	}

	

}// Backward compatibility
