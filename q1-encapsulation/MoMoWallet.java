public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;
    
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        // indicating that the first digit is 0 in every case and the rest are 9 digits
        if (phoneNumber.matches("0\\d{9}")){
            this.phoneNumber = phoneNumber;
        } else {
            throw new IllegalArgumentException("Phone number must be 10-digit number starting with 0.");
        }
        //indicating that the pin is a 4-digit number
        if (pin.matches("\\d{4}")) {
            this.pin = pin;
        } else {
            throw new IllegalArgumentException("PIN must be a 4-digit number.");
        }

        this.balance = 0.0;
    }
    public boolean deposit(double amount){
        if (amount <=0){
            System.out.println("INVALID DEPOSIT AMOUNT.");
            return false;
        }
        this.balance += amount;
        System.out.println("DEPOSIT SUCCESSFUL. NEW BALANCE: " + this.balance);
        this.transactionCount ++;
        return true;
    }
    public boolean withdraw(double amount, String pin){
        if (!this.pin.equals(pin)){
            System.out.println("INVALID PIN.");
            return false;
        }
        if (amount <= 0){
            System.out.println("INVALID WITHDRAWAL AMOUNT.");
            return false;
        }
        if (amount > this.balance){
            System.out.println("INSUFFICIENT BALANCE.");
            return false;
        }
        if (this.withdrawnToday + amount > DAILY_LIMIT){
            System.out.println("DAILY LIMIT EXCEEDED.");
            return false;
        }
        this.balance -= amount;
        this.withdrawnToday += amount;
        this.transactionCount++;
        System.out.println("WITHDRAWAL SUCCESSFUL. NEW BALANCE: " + this.balance);
        return true;
    }
    public boolean transfer(MoMoWallet to, double amount, String pin){
        if (to == null){
            System.out.println("MoMoWallet not found.");
            return false;
        }
        if (this == to){
            System.out.println("CANNOT TRANSFER TO THE SAME WALLET.");
            return false;
        }
        if (!withdraw(amount, pin)){
            return false;
        }
        if(to.deposit(amount)){
            System.out.println("TRANSACTION WAS SUCCESSFUL");
            return true;
        }else{
        System.out.println("TRANSACTION FAILED");
        return false;}
    }
    public boolean changePin(String oldPin, String newPin){
        if (!this.pin.equals(oldPin)){
            System.out.println("INVALID OLD PIN.");
            return false;
        }
        if (!newPin.matches("\\d{4}")){
            System.out.println("NEW PIN MUST BE A 4-DIGIT NUMBER.");
            return false;
        }
        this.pin = newPin;
        System.out.println("PIN CHANGE SUCCESSFUL.");
        return true;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public double getBalance() {
        return balance;
    }
    public int getTransactionCount() {
        return transactionCount;
    }
    public String getMaskedPhone(){
        String firstPart = phoneNumber.substring(0, 3);
        String lastPart = phoneNumber.substring(7);
        return firstPart + "****" + lastPart;
    }
    
    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}
