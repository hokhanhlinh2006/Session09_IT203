import java.util.*;

public class EmployeeManagement {
    static List<Employee> employees = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n*************** MENU ***************");
            System.out.println("1. Nhập thông tin nhân viên");
            System.out.println("2. Nhập thông tin quản lý");
            System.out.println("3. Tính lương nhân viên và quản lý");
            System.out.println("4. Hiển thị thông tin nhân sự");
            System.out.println("5. Sắp xếp theo lương giảm dần");
            System.out.println("6. Đếm số nhân viên và quản lý");
            System.out.println("7. Tìm kiếm theo tên");
            System.out.println("8. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    Employee emp = new Employee();
                    emp.inputData(scanner);
                    employees.add(emp);
                    break;

                case 2:
                    Manager manager = new Manager();
                    manager.inputManager(scanner);
                    employees.add(manager);
                    break;

                case 3:
                    for (Employee e : employees) {
                        e.calSalary();
                    }
                    System.out.println("Đã tính lương xong!");
                    break;

                case 4:
                    for (Employee e : employees) {
                        System.out.println("------------------");
                        e.displayData();
                    }
                    break;

                case 5:
                    employees.sort((a, b) -> Double.compare(b.getSalary(), a.getSalary()));
                    System.out.println("Đã sắp xếp theo lương giảm dần!");
                    break;

                case 6:
                    int empCount = 0, managerCount = 0;
                    for (Employee e : employees) {
                        if (e instanceof Manager) {
                            managerCount++;
                        } else {
                            empCount++;
                        }
                    }
                    System.out.println("Số nhân viên: " + empCount);
                    System.out.println("Số quản lý: " + managerCount);
                    break;

                case 7:
                    System.out.print("Nhập tên cần tìm: ");
                    String name = scanner.nextLine();
                    for (Employee e : employees) {
                        if (e.getEmployeeName().toLowerCase().contains(name.toLowerCase())) {
                            System.out.println("------------------");
                            e.displayData();
                        }
                    }
                    break;

                case 8:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 8);
    }
}
