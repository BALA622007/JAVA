class Employee {
    private static int nextEmployeeId = 1001;
    private static int totalEmployees = 0;
    private final int employeeId;
    private final String name;
    private final double salary;

    Employee(String name, double salary) {
        this.employeeId = nextEmployeeId++;
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId + " | Name: " + name
                + " | Salary: Rs. " + salary);
    }

    static int getTotalEmployees() {
        return totalEmployees;
    }
}

public class Q03_EmployeePayrollManagement {
    public static void main(String[] args) {
        Employee e1 = new Employee("Arun", 35000);
        Employee e2 = new Employee("Priya", 42000);
        Employee e3 = new Employee("Kumar", 38000);
        Employee e4 = new Employee("Divya", 45000);
        Employee e5 = new Employee("Rahul", 40000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        System.out.println("Total Employees: " + Employee.getTotalEmployees());
    }
}
