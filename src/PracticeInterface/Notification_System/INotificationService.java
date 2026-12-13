package PracticeInterface.Notification_System;

public interface INotificationService {
	
	default void sendNotification() {
	    System.out.println("INotificationService.sendNotification()...Have their Implementations");
	}
	
	private void validateRecipient() {
		System.out.println("INotificationService.validateRecipient()...Common in Both");
		
	}
	
	default void IsValidRecipient() {
		validateRecipient();
	} 
	
	static void serviceInfo() {
		
		System.out.println("100 Notification Per Day....");
		
	}

}
