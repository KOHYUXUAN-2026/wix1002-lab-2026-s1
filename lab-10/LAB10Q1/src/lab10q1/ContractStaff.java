
package lab10q1;

public class ContractStaff extends EmployeeSalarySystem {
    private static final double FIXED = 500;
    private static final double COMMISSION_RATE =0.5;
    private double totalSales;
    
    public ContractStaff(String name, double totalSales) {
        super(name);
        if (totalSales < 0) {
            throw new IllegalArgumentException("Total sales cannot be negative");
        }
        this.totalSales = totalSales;
    }

    @Override
    public String getType() {
        return "Contract";
    }

    @Override
    public double computeSalary() {
        return FIXED + COMMISSION_RATE * totalSales;
    }
    
}
