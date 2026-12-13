package PracticeInterface.Notification_System;

public class EmailService implements IEmailNotification  {
               
	    public void sendNotification() {
            	   
	    	IsValidRecipient();
	    	IEmailNotification.super.sendNotification();
	    	System.out.println("Notification send Via Email");
            	   
             }
}
