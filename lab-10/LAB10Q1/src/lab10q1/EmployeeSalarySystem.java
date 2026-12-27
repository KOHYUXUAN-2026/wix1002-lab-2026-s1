
package lab10q1;


public abstract class EmployeeSalarySystem {
    private String name;
    
    public EmployeeSalarySystem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    
    public abstract String getType();
    public abstract double computeSalary();
    
    public void display(){
        System.out.printf("%-14s %-24s RM %,10.2f%n", name, getType(), computeSalary());
    }
    
}


