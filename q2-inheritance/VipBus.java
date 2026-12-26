public class VipBus extends IntercityBus {
    private boolean hasWifi;
    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }
    @Override
    public double calculateFare(double km){
        double fare = (1.5 * super.calculateFare(km));
        return fare;
    }
    @Override
    public String getDetails(){
        return super.getDetails() + " | Wifi: " + hasWifi;
    }
    
}
