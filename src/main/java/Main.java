import javax.swing.*;
import java.awt.*;

public class Main {

    private static PayrollSystem payroll = new PayrollSystem("TechCorp");
    private static JTextArea outputArea = new JTextArea(12, 40);

    public static void main(String[] args) {

        JFrame frame = new JFrame("Payroll System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // manager
        JPanel managerPanel = new JPanel(new FlowLayout());
        JTextField managerName = new JTextField(15);
        JButton addManager = new JButton("Add Manager");

        managerPanel.setBorder(BorderFactory.createTitledBorder("Manager"));
        managerPanel.add(new JLabel("Name:"));
        managerPanel.add(managerName);
        managerPanel.add(addManager);

        addManager.addActionListener(e -> {
            Manager m = new Manager(managerName.getText(), 8000, "Management", 5);
            m.setProjectBonus("2000");
            payroll.addEmployee(m);
            outputArea.append("Manager added: " + m.getFullName() + "\n");
            managerName.setText("");
        });

        // developer
        JPanel developerPanel = new JPanel(new FlowLayout());
        JTextField devName = new JTextField(15);
        JButton addDeveloper = new JButton("Add Developer");

        developerPanel.setBorder(BorderFactory.createTitledBorder("Developer"));
        developerPanel.add(new JLabel("Name:"));
        developerPanel.add(devName);
        developerPanel.add(addDeveloper);

        addDeveloper.addActionListener(e -> {
            Developer d = new Developer(devName.getText(), 6000, "IT", "Senior", "Java");
            d.completeProject(3);
            payroll.addEmployee(d);
            outputArea.append("Developer added: " + d.getFullName() + "\n");
            outputArea.append("Email: " + d.generateEmail() + "\n");
            devName.setText("");
        });

        // designer
        JPanel designerPanel = new JPanel(new FlowLayout());
        JTextField designerName = new JTextField(15);
        JButton addDesigner = new JButton("Add Designer");

        designerPanel.setBorder(BorderFactory.createTitledBorder("Designer"));
        designerPanel.add(new JLabel("Name:"));
        designerPanel.add(designerName);
        designerPanel.add(addDesigner);

        addDesigner.addActionListener(e -> {
            Designer des = new Designer(designerName.getText(), 5500, "Design", "UI/UX", "Figma");
            des.completeDesign(4);
            payroll.addEmployee(des);
            outputArea.append("Designer added: " + des.getFullName() + "\n");
            outputArea.append("Portfolio: " + des.generatePortfolioURL() + "\n");
            outputArea.append("Signature: " + des.createSignature() + "\n");
            designerName.setText("");
        });


        //search panel


        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout());
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Employee"));


        JTextField searchNameField = new JTextField(10);
        JButton searchByName = new JButton("Search By Name");
        searchPanel.add(new JLabel("Name:"));
        searchPanel.add(searchNameField);
        searchPanel.add(searchByName);


        JTextField searchRoleField = new JTextField(10);
        JButton searchByRole = new JButton("Search By Role");
        searchPanel.add(new JLabel("Role:"));
        searchPanel.add(searchRoleField);
        searchPanel.add(searchByRole);


        mainPanel.add(searchPanel);


        searchByName.addActionListener(e -> {
            String name = searchNameField.getText().trim();
            outputArea.append(payroll.displaySearchByName(name));
        });

        searchByRole.addActionListener(e -> {
            String role = searchRoleField.getText().trim();
            outputArea.append(payroll.displaySearchByRole(role));
        });


        //action panel
        JPanel actionPanel = new JPanel();

        JButton showAll = new JButton("Show All Employees");
        JButton totalPayroll = new JButton("Total Payroll");


        JButton showResults= new JButton("Summary Data");


        showAll.addActionListener(e ->
                outputArea.append(payroll.displayAllEmployees())
        );

        totalPayroll.addActionListener(e ->
                outputArea.append("Total Payroll: $" + payroll.calculateTotalPayroll() + "\n")
        );

        searchByName.addActionListener(
                e -> outputArea.append(payroll.displaySearchByName(searchNameField.getText()) + "\n")
        );

        searchByRole.addActionListener(
                e -> outputArea.append(payroll.displaySearchByRole(searchRoleField.getText()) + "\n")
        );


        showResults.addActionListener(e -> {
            outputArea.append(payroll.showResults() + "\n");
        });





        actionPanel.add(showAll);
        actionPanel.add(totalPayroll);
        actionPanel.add(showResults);


        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);


        mainPanel.add(managerPanel);
        mainPanel.add(developerPanel);
        mainPanel.add(designerPanel);
        mainPanel.add(actionPanel);
        mainPanel.add(scrollPane);

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}
