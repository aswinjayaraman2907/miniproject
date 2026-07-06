class Employee {
    String name;
    int empId;
    double basicSalary;

    Employee(String name, int empId, double basicSalary) {
        this.name = name;
        this.empId = empId;
        this.basicSalary = basicSalary;
    }

    void displayDetails() {
        System.out.println("Employee ID : " + empId);
        System.out.println("Employee Name : " + name);
        System.out.println("Basic Salary : " + basicSalary);
    }
}

class Manager extends Employee {
    double bonus;

    Manager(String name, int empId, double basicSalary, double bonus) {
        super(name, empId, basicSalary);
        this.bonus = bonus;
    }

    double calculateSalary() {
        return basicSalary + bonus;
    }

    void displaySalary() {
        displayDetails();
        System.out.println("Bonus : " + bonus);
        System.out.println("Total Salary : " + calculateSalary());
    }
}

public class EmployeeSalarySystem {
    public static void main(String[] args) {

        Manager m = new Manager("Aswin", 101, 50000, 10000);

        System.out.println("Employee Salary Details");
        System.out.println(" ");
        m.displaySalary();
    }
}