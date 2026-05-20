
public class Email implements NotificationChannel {

	public boolean sendNotification(Notification notification) {
		// TODO Auto-generated method stub
		System.out.println("notification sent via email "+ notification);
		return Math.random()>0.3;
		
	}

}
