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

    public void displayAllEmployees() {
        employees.forEach(e -> System.out.println(e.generatePayslip()));
    }

    public void displaySearchByName(String name) {
        List<Employee> result = searchByName(name);

        if (result.isEmpty()) {
            System.out.println("No employee found with name: " + name);
        } else {
            System.out.println("\nSearch Results (Name: " + name + ")");
            result.forEach(e -> System.out.println(e.generatePayslip()));
        }
    }

    public void displaySearchByRole(String role) {
        List<Employee> result = searchByRole(role);

        if (result.isEmpty()) {
            System.out.println("No employee found with role: " + role);
        } else {
            System.out.println("\nSearch Results (Role: " + role + ")");
            result.forEach(e -> System.out.println(e.generatePayslip()));
        }
    }



}
