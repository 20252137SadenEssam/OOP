import java.util.Scanner;

class Employee {
    private String employeeName;
    private int employeeID;
    private double salary;

    public Employee() {
        this.employeeName = "";
        this.employeeID = 0;
        this.salary = 0;
    }

    public Employee(String employeeName, int employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public void increaseSalary(double percentage) {
        salary = salary + salary * percentage / 100;
    }

    public boolean isHighSalary() {
        return salary > 10000;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }
}

public class EmployeeTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of employees: ");
        int n = input.nextInt();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            input.nextLine();
            System.out.print("Name: ");
            String name = input.nextLine();
            System.out.print("ID: ");
            int id = input.nextInt();
            System.out.print("Salary: ");
            double salary = input.nextDouble();

            employees[i] = new Employee(name, id, salary);
        }

        System.out.print("\nEnter the employee number (1-" + n + ") to give a raise: ");
        int index = input.nextInt() - 1;
        System.out.print("Enter the raise percentage: ");
        double percentage = input.nextDouble();

        if (index >= 0 && index < n) {
            employees[index].increaseSalary(percentage);
        } else {
            System.out.println("Invalid employee number. No raise applied.");
        }

        System.out.println("\n--- Employee Information ---");
        for (int i = 0; i < n; i++) {
            Employee e = employees[i];
            System.out.println("Name: " + e.getEmployeeName()
                    + " | ID: " + e.getEmployeeID()
                    + " | Salary: " + e.getSalary()
                    + " | Salary > 10000: " + (e.isHighSalary() ? "Yes" : "No"));
        }

        input.close();
    }
}
