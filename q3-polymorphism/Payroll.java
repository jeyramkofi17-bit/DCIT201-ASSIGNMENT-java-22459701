public class Payroll {
    public static double totalPayroll(Employee[] staff){
        double total = 0;
        for (Employee employee : staff){
            total += employee.calculatePay();
        }
        return total;
    }
    public static double calculateBonus(Employee e){
        double pay = e.calculatePay();
        return 0.1*pay;
    }
    public static double calculateBonus(Employee e, double percentage){
        double pay = e.calculatePay();
        double bonus = (percentage/100)*pay;
        return bonus; 
    }
    public static void describe(Employee e){
        if (e instanceof HourlyEmployee hourly) {
    System.out.println("Hourly employee worked " 
        + hourly.getHoursWorked() + " hours.");
        }else if (e instanceof CommissionEmployee commission){
            System.out.println("Commission employee's total sales: GHS" 
                + commission.getSalesTotal());
        }else{
            System.out.println(e.getName()+ " is on a fixed amount.");
        }    
    }
    

}
