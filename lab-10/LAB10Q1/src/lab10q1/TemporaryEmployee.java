
package lab10q1;

public class TemporaryEmployee extends EmployeeSalarySystem{
    private static final double RATE_PER_HOUR = 15;
    private double hours;

    public TemporaryEmployee(String name, double hours) {
        super(name);
        if (hours < 0) {
            throw new IllegalArgumentException("Hours cannot be negative");
        }
        this.hours = hours;
    }

    @Override
    public String getType() {
        return "Temporary";
    }

    @Override
    public double computeSalary() {
        return RATE_PER_HOUR * hours;
    }
}
