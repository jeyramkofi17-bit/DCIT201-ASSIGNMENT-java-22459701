public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        // Pass the recipient and message to the parent constructor
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        // Must start with 0 and contain exactly 10 digits
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        // Each 160 characters, or part of 160, costs GHS 0.05
        int messageLength = getMessage().length();
        return Math.ceil(messageLength / 160.0) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime;
    }
}