package PracticeInterface;

public class CardPayment implements PaymentSystem {
	
	public void processPayment(double amount) {
		
		if(IsvalidateAmount(amount)) {
			System.out.println("Transaction of amount by Card  of amount " + amount + " Succesfully");
		}else {
			System.out.println("Wrong amount Input ! Please Input valid Amount");
		}
		
	}

}
