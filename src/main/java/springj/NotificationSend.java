package springj;

public class NotificationSend {
    private NotificationService notificationService;

    public NotificationSend(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void send(String message) {
        notificationService.sendNotification(message);
    }
}
