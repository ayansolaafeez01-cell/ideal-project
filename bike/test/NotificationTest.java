import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SMSNotificationTest {
    @Test
    public void testSMSCanSendMessage() {
        SMSNotification sms = new SMSNotification();
        String result = sms.send("Hello");
        assertEquals("SMS sent successfully! Message: Hello", result);
    }
}
