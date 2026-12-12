package Day_8_Methods;

public class SendEmail {

	boolean  sendEmail(String recipient,String message) {
		
		System.out.println("Validating racipient : " + recipient);
		
		System.out.println("Message is : " + message);
		
		System.out.println("Email sent Successfully ...");
		
		return true;
	}
	
	
	public static void main(String[] args) {
	
		SendEmail se = new SendEmail();
		
		
		se.sendEmail("PrateekJ@gmail.com","What's Going On In Sagar , Congratulation for Wedding Brotha");

	}

}
