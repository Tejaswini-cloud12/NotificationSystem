
public class SMS implements 	NotificationChannel{

	public boolean sendNotification(Notification notification) {
		
		  System.out.println("notification via sms sent" + notification);
	
		return true;
	}



	
}
