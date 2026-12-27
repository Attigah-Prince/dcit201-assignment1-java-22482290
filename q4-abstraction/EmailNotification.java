// Name: Attigah Prince Yaw
// Student ID: 22482290
// Question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        int at = getRecipient().indexOf('@');
       
        return at >= 0 && getRecipient().indexOf('.', at) > at;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return getChannel() + " to " + getRecipient() + " scheduled for " + dateTime;
    }
}
