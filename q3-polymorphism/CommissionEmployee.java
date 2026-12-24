//DZIMABI RUBY
// Student ID: 22481188
// Question 3
public class CommissionEmployee extends Employee{
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double monthlySalary, double salesTotal, double commissionRate) {
        super(name, staffId, monthlySalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }
    @Override
    public String getRole() { return "Commission"; }
}
