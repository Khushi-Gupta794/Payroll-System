public class Manager extends Employee {

    private int teamSize;
    private double projectBonus;

    public Manager(String name, double salary, String dept, int teamSize) {
        super(name, salary, dept);
        this.teamSize = teamSize;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * 1.20 + projectBonus + getBonus();
    }

    @Override
    public double getBonus() {
        return teamSize * 500;
    }

    @Override
    public String getRole() {
        return "Manager";
    }


    public void setProjectBonus(double bonus) {
        this.projectBonus = bonus;
    }

    public void setProjectBonus(String bonus) {
        this.projectBonus = Double.parseDouble(bonus);
    }
}
