package employee.management.system;

/**
 *
 * @author Ahmed
 */
public abstract class Employee implements Payable {

    private int id;
    private String name;
    private double baseSalary;
    private Department department;

    // Constructor
    public Employee(int id, String name, double baseSalary) {
        setId(id);
        setName(name);
        setBaseSalary(baseSalary);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public Department getDepartment() {
        return department;
    }

    // Setters
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive.");
        }

        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty.");
        }

        this.name = name;
    }

    public void setBaseSalary(double baseSalary) {
        if (!Double.isFinite(baseSalary) || baseSalary < 0) {
            throw new IllegalArgumentException("Invalid base salary.");
        }

        this.baseSalary = baseSalary;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    // Validate all information before updating
    public void updateInformation(String name, double baseSalary) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty.");
        }

        if (!Double.isFinite(baseSalary) || baseSalary < 0) {
            throw new IllegalArgumentException("Invalid base salary.");
        }

        this.name = name;
        this.baseSalary = baseSalary;
    }

}
