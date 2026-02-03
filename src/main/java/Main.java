import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PayrollSystem payroll = new PayrollSystem("TechCorp");

        System.out.print("Enter Manager Name: ");
        Manager m = new Manager(sc.nextLine(), 8000, "Management", 5);
        m.setProjectBonus("2000");
        payroll.addEmployee(m);

        System.out.print("Enter Developer Name: ");
        Developer d = new Developer(sc.nextLine(), 6000, "IT", "Senior", "Java");
        d.completeProject(3);
        payroll.addEmployee(d);

        System.out.print("Enter Designer Name: ");
        Designer des = new Designer(sc.nextLine(), 5500, "Design", "UI/UX", "Figma");
        des.completeDesign(4);
        payroll.addEmployee(des);

        System.out.print("Enter name to search: ");
        String name = sc.nextLine();
        payroll.displaySearchByName(name);

        System.out.print("Enter role to search: ");
        String role = sc.nextLine();
        payroll.displaySearchByRole(role);

        payroll.displayAllEmployees();

        System.out.println("Total Payroll: $" + payroll.calculateTotalPayroll());
        System.out.println("Developer Email: " + d.generateEmail());
        System.out.println("Designer Portfolio: " + des.generatePortfolioURL());
        System.out.println("Designer Signature: " + des.createSignature());

        sc.close();
    }
}
