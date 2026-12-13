package PracticeInterface.Notification_System;

public class SmsService implements ISmsNotification {
	
	public void sendNotification() {
		
		IsValidRecipient();
		ISmsNotification.super.sendNotification();
		System.out.println("Notification Via SMS");
		
	}

}
