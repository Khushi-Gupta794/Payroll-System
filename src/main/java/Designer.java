public class Designer extends Employee {

    private String designTool;
    private int designsCompleted;
    private String specialization;

    public Designer(String name, double salary, String dept,
                    String specialization, String tool) {
        super(name, salary, dept);
        this.specialization = specialization;
        this.designTool = tool;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * 1.15 + getBonus();
    }

    @Override
    public double getBonus() {
        return designsCompleted * 250;
    }

    @Override
    public String getRole() {
        return specialization + " Designer";
    }


    public void completeDesign() {
        designsCompleted++;
    }

    public void completeDesign(int count) {
        designsCompleted += count;
    }

    public void completeDesign(String spec, int count) {
        this.specialization = spec;
        designsCompleted += count;
    }

    public String generatePortfolioURL() {
        return "https://portfolio.techcorp.com/" + getFirstName().toLowerCase() + getLastName().toLowerCase();
    }

    public String createSignature() {
        return "✎" + getInitials() + " | " + designTool + " | " + specialization;
    }
}
