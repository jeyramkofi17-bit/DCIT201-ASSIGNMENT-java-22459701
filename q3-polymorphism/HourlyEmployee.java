public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;
    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked){
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    public double calculatePay(){
        if (hoursWorked <= 160){
            double pay = hourlyRate * hoursWorked;
            return pay;
        } else{
            double overtimeHours = hoursWorked - 160;
            double overtimePay = overtimeHours * hourlyRate * 1.5;
            return (hourlyRate * 160) + overtimePay;
            
        }
    }
     
     @Override
     public String getRole() {
         return "Hourly";
     }
     public double getHoursWorked(){
        return hoursWorked;
     }

}