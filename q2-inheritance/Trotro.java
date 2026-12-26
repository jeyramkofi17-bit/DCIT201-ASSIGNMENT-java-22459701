public class Trotro extends Vehicle {
    private String route;
    public Trotro(String registrationNumber, int capacity, double baseFare, String route){
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }
    @Override
    public double calculateFare(double km){
        double fare = baseFare + (0.8 * km);
        return fare;
    }
    public String getDetails(){
        return super.getDetails() + " | " + "Route: " + route;
    }
    
}
