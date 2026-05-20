import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Notification notification=new Notification("teju", " interested", "PFRESUME");
		List<NotificationChannel> ch=new ArrayList<>();
		ch.add(new Email());
		ch.add(new SMS());
		NotificationService service=new NotificationService(ch);
		service.send(notification);

	}

}
