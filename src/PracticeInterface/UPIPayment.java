package PracticeInterface;

public class UPIPayment implements PaymentSystem {

	public void processPayment(double amount) {
		
		if(IsvalidateAmount(amount)) {
			System.out.println("Transaction of amount by UPI of amount  " + amount + " Succesfully");
		}else {
			System.out.println("Wrong amount Input ! Please Input valid Amount");
		}
		
	}
	
}
