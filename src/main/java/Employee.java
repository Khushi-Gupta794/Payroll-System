import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public abstract class Employee {
    private String employeeId;
       private String fullName;
       private String firstName;
       private String middleName;
       private String lastName;
       private double baseSalary;
       private String department;




     public String getEmployeeId() {
         return employeeId;
     }

     public void setEmployeeId(String employeeId) {
         this.employeeId = employeeId;
     }

     public String getFullName() {
         return fullName;
     }

     public void setFullName(String fullName) {
         this.fullName = fullName;
     }

     public String getFirstName() {
         return firstName;
     }

     public void setFirstName(String firstName) {
         this.firstName = firstName;
     }

     public String getMiddleName() {
         return middleName;
     }

     public void setMiddleName(String middleName) {
         this.middleName = middleName;
     }

     public String getLastName() {
         return lastName;
     }

     public void setLastName(String lastName) {
         this.lastName = lastName;
     }

     public double getBaseSalary() {
         return baseSalary;
     }

     public void setBaseSalary(double baseSalary) {
         this.baseSalary = baseSalary;
     }

     public String getDepartment() {
         return department;
     }

     public void setDepartment(String department) {
         this.department = department;
     }

    public Employee(String fullName, double baseSalary, String department) {
        this.fullName = formatName(fullName);
        this.baseSalary = baseSalary;
        this.department = department;
        parseName();
        this.employeeId = generateEmployeeId();
    }


    protected void parseName() {
        String[] parts = fullName.split("\\s+");
        firstName = parts[0];
        lastName = parts[parts.length - 1];
        middleName = (parts.length > 2) ? parts[1] : "";
    }
       public String generateEmployeeId(){
        String init = getInitials();
        int randomNumber = (int)(Math.random() * 10000);
        return getRole() + "_" + init + "_" + randomNumber;
       }

       protected String  formatName(String name){
           if (name == null || name.trim().isEmpty()) {
               return "Unknown";
           }
       return Arrays.stream(name.trim().split("\\s+"))
       .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase())
                   .collect(Collectors.joining(" "));
       }

       protected String getInitials() {
           return Arrays.stream(fullName.trim().split("\\s+"))
                   .map(word -> String.valueOf(Character.toUpperCase(word.charAt(0))))
                   .collect(Collectors.joining());
       }

    public String generatePayslip() {
        return "\n---- PAYSLIP ----" +
                "\nID: " + employeeId +
                "\nName: " + fullName +
                "\nRole: " + getRole() +
                "\nDepartment: " + department +
                "\nBase Salary: $" + baseSalary +
                "\nBonus: $" + getBonus() +
                "\nTotal Salary: $" + calculateSalary() +
                "\n-----------------\n";
    }

        abstract double calculateSalary();

        abstract double getBonus();

        abstract String getRole();


}
