public class Manager extends Employee {
    private String department;

    public Manager(String name, double basicSalary, String department) {
        super(name, basicSalary); // gọi constructor lớp cha
        this.department = department;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // dùng lại phương thức lớp cha
        System.out.println("Phòng ban: " + department);
    }
}
