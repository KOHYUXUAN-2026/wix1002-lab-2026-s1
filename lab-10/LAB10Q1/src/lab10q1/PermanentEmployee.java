
package lab10q1;

public class PermanentEmployee extends EmployeeSalarySystem {
    private char category;
    
    public PermanentEmployee(String name, char category) {
        super(name);
        category = Character.toUpperCase(category);
        if (category != 'A' && category != 'B' && category != 'C') {
            throw new IllegalArgumentException("Category must be A, B or C, not " + category);
        }
        this.category = category;
    }

    @Override
    public String getType() {
        return "Permanent (category " + category + ")";
    }

    @Override
    public double computeSalary() {
        return switch (category) {
            case 'A' -> 4000;
            case 'B' -> 3000;
            default -> 2000;     // 'C': the constructor allows nothing else
        };
    }
}
