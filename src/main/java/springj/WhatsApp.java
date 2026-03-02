package springj;

public class WhatsApp implements NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("Email sent: " + message);
    }
}
