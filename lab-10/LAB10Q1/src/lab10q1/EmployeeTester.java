
package lab10q1;

public class EmployeeTester {
    public static void main(String[] args) {
        
        EmployeeSalarySystem[] staff = {
            new PermanentEmployee("Aina", 'A'),
            new PermanentEmployee("Ben", 'B'),
            new PermanentEmployee("Chong", 'c'),
            new ContractStaff("Devi", 7300),
            new ContractStaff("Eric", 0),
            new TemporaryEmployee("Farah", 86),
            new TemporaryEmployee("Gopal", 12.5)
        };

        System.out.printf("%-14s %-24s %13s%n", "Name", "Type", "Monthly salary");
        double total = 0;
        
        for (EmployeeSalarySystem e : staff) {
            e.display();
            total += e.computeSalary();
        }
        System.out.printf("%-39s RM %,10.2f%n", ("Total for " + staff.length + " staff"), total);

        
        try {
            new PermanentEmployee("Hana", 'D');
        } catch (IllegalArgumentException ex) {
            System.out.println("Not created: " + ex.getMessage());
        }
        
        try {
            new ContractStaff("Irene", -150);
        } catch (IllegalArgumentException ex) {
            System.out.println("Not created: " + ex.getMessage());
        }
        
        try {
            new TemporaryEmployee("Jesyln", -1);
        } catch (IllegalArgumentException ex) {
            System.out.println("Not created: " + ex.getMessage());
        }
        
    }
}
