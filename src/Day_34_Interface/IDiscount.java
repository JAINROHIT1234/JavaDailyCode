package Day_34_Interface;

public interface IDiscount {
	
	int MAX_DISCOUNT=100;  // it is byDefault public static final --> constant 
	// java not allow to make object of interface 
	
	// public abstract (abstract meaning thought or kind of idea but not exist in real )
	// It is by default like this 

	int calculateDiscount(int amount , int rate) ;
	
	void calculateDiscountTax(int taxAmount , int rate);
	
	

}
