
public class PayrollTest {
    public static void main(String[] args) {

        
        Employee e = new Employee("Joshua Konatey", "232432-75", 17345);

        HourlyEmployee e1 = new HourlyEmployee(
            "Ivy Nana Yaa Acheampong", "223445-06", 40, 267
        );

        Intern i1 = new Intern("Johnson Jonathan Damba", "234443-i43");

        CommissionEmployee e3 = new CommissionEmployee(
            "Dr. Francis S.M duBois", "232323-56", 5400, 256, 0.45
        );

        
        Employee[] employees = {e, e1, i1, e3};

       
        System.out.println("===== EMPLOYEE DETAILS =====");
        for (Employee employee : employees) {
            System.out.println(employee);
        }

     
        System.out.println("\n===== TOTAL PAYROLL =====");
        System.out.println("Total Payroll: GHS " +
            Payroll.totalPayroll(employees));

    
        System.out.println("\n===== BONUS TESTS =====");
        System.out.println("Default 10% bonus: GHS " +
            Payroll.calculateBonus(e));

        
        System.out.println("15% bonus: GHS " +
            Payroll.calculateBonus(e, 15));

        
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");
        for (Employee employee : employees) {
            Payroll.describe(employee);
        }
    }
}
