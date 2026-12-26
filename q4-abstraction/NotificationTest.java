public class NotificationTest {
    public static void main(String[] args) {

        
        NotificationService service = new NotificationService();

        
        Notification sms = new SmsNotification(
                "0241234567",
                "Your examination results are now available."
        );

        Notification email = new EmailNotification(
                "student@gmail.com",
                "Please check your university email."
        );

        Notification push = new PushNotification(
                "tok_123456789",
                "You have received a new announcement."
        );
       

        
        service.add(sms);
        service.add(email);
        service.add(push);

        
        System.out.println("=== SENDING NOTIFICATIONS ===");

        double totalCost = service.sendAll();

        System.out.println("Total Cost: GHS "
                + String.format("%.2f", totalCost));

        // Test scheduling
        System.out.println("\n=== SCHEDULING NOTIFICATIONS ===");

        service.scheduleAll("2026-12-27 08:00");
    }
}