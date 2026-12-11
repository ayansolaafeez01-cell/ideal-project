public class SMSNotification implements NotificationChannel {

    @Override
    public String send(String message) {
        return "SMS sent successfully! Message: " + message;
    }
}