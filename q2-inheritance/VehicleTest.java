public class VehicleTest {
    public static void main(String[] args) {
        //DataType[] arrayName = new DataType[size]; that how to declare an array in java
        Vehicle[] vehicles = new Vehicle[5];
        Vehicle vehicle1 = new Taxi("GN-2276-25", 5.0, true);
        Vehicle vehicle2 = new Trotro("GE-1113-24", 15, 3.0, "Kasoa - Madina");
        Vehicle vehicle3 = new IntercityBus("GW-1256-24", 50, 10.0, "STC TRANSPORT");
        Vehicle vehicle4 = new VipBus("GX-7890-24", 40, 15.0, "VVIP TRANSPORT", true);
        Vehicle vehicle5 = new Taxi("GN-1456-26", 4.0, false);
        vehicles[0] = vehicle1;
        vehicles[1] = vehicle2;
        vehicles[2] = vehicle3;
        vehicles[3] = vehicle4;
        vehicles[4] = vehicle5;
         // for(DataType variable: arrayName){
    //     System.out.println(variable.getDetails());
    // }
    for(Vehicle vehicle: vehicles){
        System.out.println(vehicle.getDetails());
        System.out.println("Fare for 20km: " + vehicle.calculateFare(20));
        System.out.println();
    }

    
    }
}
