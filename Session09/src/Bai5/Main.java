import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new OfficeEmployee("An", 8000000, 2000000));
        employees.add(new ProductionEmployee("Bình", 120, 50000));
        employees.add(new OfficeEmployee("Chi", 9000000, 1500000));

        double totalSalary = 0;

        for (Employee e : employees) {
            totalSalary += e.calculateSalary();
        }

        System.out.println("Tổng lương phải trả: " + totalSalary);
    }
}
