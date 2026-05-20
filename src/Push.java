
public class Push implements NotificationChannel {

	public boolean sendNotification(Notification notification) {
		System.out.println("notification via push sent " + notification);
		return true;
		
	}

}
