// Name: Attigah Prince Yaw
// Student ID: 22482290
// Question 4

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
       
        return Math.ceil(getMessage().length() / 160.0) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return getChannel() + " to " + getRecipient() + " scheduled for " + dateTime;
    }
}
