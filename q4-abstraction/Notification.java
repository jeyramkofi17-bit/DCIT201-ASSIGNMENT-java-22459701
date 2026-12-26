public abstract class Notification{
    private final String recipient;
    private final String message;
    public Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }
    public String getRecipient(){
        return recipient;
    }
    public String getMessage(){
        return message;
    }
    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send(){
        String preview = message.length() > 30
        ? message.substring(0, 30) + "..."
        : message;
        if (!isValidRecipient()){
            return "Notification failed: Invalid Recipient";
        }else{
            return "Channel: " + getChannel()
            + ", Recipient: " + recipient
            + ", Message: " + preview
            + ", Cost: GHS " + getCost();
        }
    }
    
}