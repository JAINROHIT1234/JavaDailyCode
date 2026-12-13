package Day_36_static_method_in_Interface;

public interface IPaymentService {
	
	
	void processPayment(double amount);
	
	default void printReceipt() {
//		validateAmount(8000);
		System.out.println("Payment has been Successfull");
		
	}
	
	default void validateAmount(double amount) {
		 
		if(amount>0 && amount!=0) {
			System.out.println("Transaction on a way ! Please wait");
		}else {
			System.out.println("Please Enter Positive Amount");
			return;
			
		}
		
	}
	
	
	private static void showCompanyName(){
		String companyName="AmazonServices";
		System.out.println("CompanyName : " + companyName);		
	}
	
	public static void paymentRules() {
		
		System.out.println("Rules you must Need to follow for Payment: ");
		showCompanyName();
		
	}
	

}
