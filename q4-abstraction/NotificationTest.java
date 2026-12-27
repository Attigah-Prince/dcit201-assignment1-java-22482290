// Name: Attigah Prince Yaw
// Student ID: 22482290
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new SmsNotification("0209876543", "Reminder: ".repeat(20)));   // 200 characters
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results have been published on the portal."));
        service.add(new PushNotification("tok_abc123456", "Lab moved to Room 3."));
        service.add(new EmailNotification("kofi.example.com", "This one should fail."));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-15 09:00");
    }
}
