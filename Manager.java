import java.util.Scanner;

public class Manager extends Employee {
    private String position;
    private String department;

    // Constructor không tham số
    public Manager() {
    }

    // Constructor đầy đủ tham số
    public Manager(String employeeId, String employeeName, int age,
                   double salaryRate, String position, String department) {
        super(employeeId, employeeName, age, salaryRate);
        this.position = position;
        this.department = department;
        calSalary();
    }

    // Getter & Setter
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Nhập thông tin quản lý
    public void inputManager(Scanner scanner) {
        super.inputData(scanner);

        System.out.print("Nhập vị trí quản lý: ");
        this.position = scanner.nextLine();

        System.out.print("Nhập phòng ban: ");
        this.department = scanner.nextLine();
    }

    // Ghi đè tính lương
    @Override
    public void calSalary() {
        this.salary = this.salaryRate * BASIC_SALARY * 1.2;
    }

    // Hiển thị
    @Override
    public void displayData() {
        super.displayData();
        System.out.println("Vị trí: " + position);
        System.out.println("Phòng ban: " + department);
    }
}
