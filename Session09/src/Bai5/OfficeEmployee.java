public class OfficeEmployee extends Employee {

    private double basicSalary;
    private double bonus;

    public OfficeEmployee(String name, double basicSalary, double bonus) {
        super(name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + bonus;
    }
}
