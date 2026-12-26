public class Taxi extends Vehicle{
    private boolean airConditioned;
    public Taxi(String registrationNumber, double baseFare, boolean airConditioned){
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }
    public double calculateFare(double km){
        if (airConditioned){
            return super.calculateFare(km) + (0.2 *super.calculateFare(km));
        } else {
            return super.calculateFare(km);
        }
    }
    public String getDetails(){
        return super.getDetails() + " | A/C: " + airConditioned;
    }
}
