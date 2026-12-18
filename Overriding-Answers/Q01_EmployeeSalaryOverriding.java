    class Employee {
    protected int employeeId;
    protected String employeeName;

    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    protected double calculateSalary() {
        return 0.0;
    }

    void displaySalary() {
        System.out.println(employeeName + " (ID: " + employeeId + ") Salary: Rs. " + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    private double basicSalary;

    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + basicSalary * 0.20 + basicSalary * 0.10;
    }
}

class ContractEmployee extends Employee {
    private int workingDays;
    private double dailyWage;

    ContractEmployee(int id, String name, int workingDays, double dailyWage) {
        super(id, name);
        this.workingDays = workingDays;
        this.dailyWage = dailyWage;
    }

    @Override
    public double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {
    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    public double calculateSalary() {
        return 12000.0;
    }
}

public class Q01_EmployeeSalaryOverriding {
    public static void main(String[] args) {
        Employee[] employees = {
            new PermanentEmployee(101, "Arun", 50000),
            new ContractEmployee(102, "Priya", 20, 1500),
            new Intern(103, "Kavin")
        };

        for (Employee employee : employees) {
            employee.displaySalary();
        }

        System.out.println("\\nBase protected to derived public is valid.");
        System.out.println("Changing the derived method to private is invalid because visibility is reduced.");
    }
}
