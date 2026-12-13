package PracticeInterface.Notification_System;

public class MainNotificationManagSystem {

	public static void main(String[] args) {
		
		INotificationService notySer = new EmailService();
		INotificationService.serviceInfo();
		
//		Not allow calling like this , the can be called inside the implemented method 
		
//		IEmailNotification.super.sendNotification();
		notySer.sendNotification();
		notySer = new SmsService();

		// Not allowed calling like this we can call parent class interface method like this 
        //	only where it implement not anywhere  
		
//		ISmsNotification.super.sendNotification();
		notySer.sendNotification();
		
		
		

	}

}
