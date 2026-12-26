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
        // Find the positions of @ and the dot after it
        int atPosition = getRecipient().indexOf('@');
        int dotPosition = getRecipient().indexOf('.', atPosition + 1);

        // The @ must exist, and a dot must come after it
        return atPosition != -1 && dotPosition > atPosition + 1;
    }

    @Override
    public double getCost() {
        // Email notifications are free
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
}