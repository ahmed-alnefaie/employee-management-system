package employee.management.system;

/**
 *
 * @author Ahmed
 */
public class Developer extends Employee {

    private int overtimeHours; // Number of extra working hours
    private double overtimeRate; // Payment per overtime hour

    // Constructor
    public Developer(int id, String name, double baseSalary,
            int overtimeHours, double overtimeRate) {

        super(id, name, baseSalary);
        setOvertimeHours(overtimeHours);
        setOvertimeRate(overtimeRate);
    }

    // Getters
    public int getOvertimeHours() {
        return overtimeHours;
    }

    public double getOvertimeRate() {
        return overtimeRate;
    }

    // Setters
    // Validate and set overtime hours
    public void setOvertimeHours(int overtimeHours) {
        if (overtimeHours < 0) {
            throw new IllegalArgumentException("Overtime hours cannot be negative.");
        }

        this.overtimeHours = overtimeHours;
    }

    // Validate and set overtime rate
    public void setOvertimeRate(double overtimeRate) {
        if (!Double.isFinite(overtimeRate) || overtimeRate < 0) {
            throw new IllegalArgumentException("Invalid overtime rate.");
        }

        this.overtimeRate = overtimeRate;
    }

    // Calculate total salary
    @Override
    public double calculateSalary() {
        return getBaseSalary() + (overtimeHours * overtimeRate);
    }
}
