package entities;

public class FullTimeEmployee extends Employee {
    private double baseSalary;

    public FullTimeEmployee(int id, String firstName, String lastName, double baseSalary) {
        super(id, firstName, lastName);
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }
    public void setBaseSalary(double baseSalary) {
        System.out.println("Hello");;
    }
}
