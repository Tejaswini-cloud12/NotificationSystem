import java.util.List;

public class NotificationService {
	
	List<NotificationChannel> channels;
	int maxRetries=3;
	
	
	

	public NotificationService(List<NotificationChannel> ch) {
		// TODO Auto-generated constructor stub
		this.channels=ch;
	}



	public void send(Notification notification) {
		boolean sent=false;
		
		for(NotificationChannel ch:channels ) {
			
			for(int i=0;i<maxRetries;i++) {
				
				sent=ch.sendNotification(notification);
				if(sent) {
					System.out.println("sent successfully");
					break;
					
				}else {
					System.out.println("retry"+ i+1 +" failed");
				}
				if(!sent) {
					System.out.println("primary channel failes.trying next one");
					continue;
				}
				break;
				
			}
		
	}
	
}
}
