// Name: DZIMABI RUBY
// Student ID: 22481188
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Akua Owusu", "S001", 4000),
                new HourlyEmployee("Yaw Darko", "H001", 20, 170),
                new CommissionEmployee("Esi Appiah", "C001", 2000, 15000, 0.05),
                new Intern("Kwame Asante", "I001")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}

