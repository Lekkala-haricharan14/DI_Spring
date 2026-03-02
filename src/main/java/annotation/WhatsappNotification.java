package annotation;

public class WhatsappNotification implements Notification{
    @Override
    public void send(String message) {
        System.out.println("WhatsApp notification sent: " + message);
    }
}
