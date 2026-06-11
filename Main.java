class Employee {

    private int empId;
    private String name;
    private double salary;

    public Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double newSalary) {
        if (newSalary > 0 && newSalary > salary) {
            salary = newSalary;
        } else {
            System.out.println("Invalid salary update");
        }
    }

    public void displayEmployee() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class Main {
    public static void main(String[] args) {

        Employee emp = new Employee(101, "Jeevitha", 25000);

        emp.displayEmployee();

        System.out.println("---- After Salary Update ----");

        emp.setSalary(30000);

        emp.displayEmployee();
    }
}
