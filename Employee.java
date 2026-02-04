import java.util.Scanner;

public class Employee {
    protected String employeeId;   // E***
    protected String employeeName; // 8–50 ký tự
    protected int age;             // >=18
    protected double salaryRate;   // >0
    protected static final double BASIC_SALARY = 1_300_000;
    protected double salary;

    // Constructor không tham số
    public Employee() {
    }

    // Constructor đầy đủ tham số
    public Employee(String employeeId, String employeeName, int age, double salaryRate) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.age = age;
        this.salaryRate = salaryRate;
        calSalary();
    }

    // Getter & Setter
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalaryRate() {
        return salaryRate;
    }

    public void setSalaryRate(double salaryRate) {
        this.salaryRate = salaryRate;
    }

    public double getSalary() {
        return salary;
    }

    // Nhập dữ liệu
    public void inputData(Scanner scanner) {
        System.out.print("Nhập mã nhân viên (E***): ");
        this.employeeId = scanner.nextLine();

        System.out.print("Nhập tên nhân viên: ");
        this.employeeName = scanner.nextLine();

        System.out.print("Nhập tuổi: ");
        this.age = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập hệ số lương: ");
        this.salaryRate = Double.parseDouble(scanner.nextLine());
    }

    // Tính lương
    public void calSalary() {
        this.salary = this.salaryRate * BASIC_SALARY;
    }

    // Hiển thị
    public void displayData() {
        System.out.println("Mã NV: " + employeeId);
        System.out.println("Tên NV: " + employeeName);
        System.out.println("Tuổi: " + age);
        System.out.println("Hệ số lương: " + salaryRate);
        System.out.println("Lương: " + salary);
    }
}
