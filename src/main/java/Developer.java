public class Developer extends Employee {

    private String programmingLanguage;
    private int projectsCompleted;
    private String skillLevel;

    public Developer(String name, double salary, String dept,
                     String skillLevel, String language) {
        super(name, salary, dept);
        this.skillLevel = skillLevel;
        this.programmingLanguage = language;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + skillAllowance() + getBonus();
    }

    private double skillAllowance() {
        switch (skillLevel.toLowerCase()) {
            case "senior": return getBaseSalary() * 0.25;
            case "mid": return getBaseSalary() * 0.15;
            default: return getBaseSalary() * 0.05;
        }
    }

    @Override
    public double getBonus() {
        return projectsCompleted * 300;
    }

    @Override
    public String getRole() {
        return skillLevel + " Developer";
    }


    public void completeProject() {
        projectsCompleted++;
    }

    public void completeProject(int count) {
        projectsCompleted += count;
    }

    public String generateEmail() {
        return getFirstName().substring(0, 1).toLowerCase() +
                getLastName().toLowerCase() + "@techcorp.com";
    }
}
