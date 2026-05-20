
public class Notification {
	String to;
	String message;
	String subject;

	
	
	public Notification(String to, String sub, String msg) {
		// TODO Auto-generated constructor stub
		this.to=to;
		this.subject=sub;
		this.message=msg;
	}



	public String toString() {
		return "Notification to "+ this.to +" Notification Message " + this.message
				+"Notification Subject "+ this.subject;
  }
}
