
// Name: Ernestina Opoku 
// Student ID: 22483309
// Question 3: Polymorphism Test

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 4500.00),
            new HourlyEmployee("Kwame Asante", "H002", 25.00, 180),
            new CommissionEmployee("Adjoa Darko", "C003", 2000.00, 50000.00, 0.05),
            new Intern("Yaw Mensah", "I004")
        };

        System.out.println("=== Staff ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n=== Bonuses for first employee ===");
        System.out.printf("10%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\n=== Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}