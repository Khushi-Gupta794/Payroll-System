import java.util.*;
import java.util.stream.Collectors;

public class PayrollSystem {

    private List<Employee> employees = new ArrayList<>();
    private String companyName;

    public PayrollSystem(String companyName) {
        this.companyName = companyName;
    }

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void removeEmployee(String id) {
        boolean removed = employees.removeIf(
                e -> e.getEmployeeId().equalsIgnoreCase(id)
        );

        if (removed) {
            System.out.println("Employee with ID " + id + " removed successfully.");
        } else {
            System.out.println("No employee found with ID: " + id);
        }
    }


    public List<Employee> searchByName(String name) {
        return employees.stream()
                .filter(e -> e.getFullName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Employee> searchByRole(String role) {
        return employees.stream()
                .filter(e -> e.getRole().toLowerCase().contains(role.toLowerCase()))
                .collect(Collectors.toList());
    }

    public double calculateTotalPayroll() {
        return employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
    }

    public String displayAllEmployees() {
        StringBuilder sb= new StringBuilder();
        for(Employee emp : employees){
            sb.append(emp.generatePayslip()).append("\n");
        }

        return sb.toString();

    }

    public String displaySearchByName(String name) {
        List<Employee> result = searchByName(name);

        if (result.isEmpty()) {
            return "No employee found with name: " + name + "\n";
        }

        StringBuilder sb = new StringBuilder();

        for (Employee e : result) {
            sb.append(e.generatePayslip()).append("\n");
        }

        return sb.toString();
    }


    public String displaySearchByRole(String role) {
        List<Employee> result = searchByRole(role);

        if (result.isEmpty()) {
            return "No employee found with role: " + role + "\n";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\nSearch Results (Role: ").append(role).append(")\n");

        for (Employee e : result) {
            sb.append(e.generatePayslip()).append("\n");
        }

        return sb.toString();
    }


    public String showResults() {
        if (employees.isEmpty()) {
            return "No employees in the company yet.\n";
        }

        StringBuilder sb = new StringBuilder();

        sb.append("\n========= COMPANY PAYROLL REPORT =========\n");
        sb.append("Company: ").append(companyName).append("\n");
        sb.append("Total Employees: ").append(employees.size()).append("\n");

        double totalPayroll = employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();

        double totalBonus = employees.stream()
                .mapToDouble(Employee::getBonus)
                .sum();

        sb.append("Total Payroll Amount: $").append(totalPayroll).append("\n");
        sb.append("Total Bonus Paid: $").append(totalBonus).append("\n");

        sb.append("\n--- Employee Count by Role ---\n");
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getRole, Collectors.counting()))
                .forEach((role, count) -> sb.append(role).append(" : ").append(count).append("\n"));

        sb.append("\n--- Salary Summary by Role ---\n");
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getRole, Collectors.summarizingDouble(Employee::calculateSalary)))
                .forEach((role, stats) -> {
                    sb.append("Role: ").append(role).append("\n");
                    sb.append("  Count   : ").append(stats.getCount()).append("\n");
                    sb.append("  Total   : $").append(stats.getSum()).append("\n");
                    sb.append("  Average : $").append(stats.getAverage()).append("\n");
                });

        sb.append("==========================================\n");

        return sb.toString();
    }

}
