// Ofei Sally Asor Nana Yaa - 22438791
// Question 3 - Polymorphism


public class PayrollTest {

    public static void main(String[] args) {

        Employee employee1 = new Employee(
                "Benjamin Crownson", "EMP001", 5000.00
        );

        Employee employee2 = new HourlyEmployee(
                "Miranda Johnson", "EMP002", 25.00, 180
        );

        Employee employee3 = new CommissionEmployee(
                "Liya Asamoah", "EMP003", 2000.00, 10000.00, 0.10
        );

        Employee employee4 = new Intern(
                "Kyle Afrani", "EMP004"
        );

        Employee[] staff = {
                employee1,
                employee2,
                employee3,
                employee4
        };

        System.out.println("EMPLOYEE PAYROLL REPORT");
        System.out.println("=======================");

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));

            System.out.printf("Default Bonus: GHS %.2f%n",
                    Payroll.calculateBonus(employee));

            System.out.println("-----------------------");
        }

        System.out.println("Custom Bonus (15%) for Benjamin: GHS "
                + String.format("%.2f",
                Payroll.calculateBonus(employee1, 15.0)));

        System.out.println();

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));
    }
}
