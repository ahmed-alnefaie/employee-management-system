package employee.management.system;

/**
 *
 * @author Ahmed
 */
public class Manager extends Employee {

    private double bonus;

    // Constructor
    public Manager(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        setBonus(bonus);
    }

    // Getter
    public double getBonus() {
        return bonus;
    }

    // Setter
    // Validate and set the bonus
    public void setBonus(double bonus) {
        if (!Double.isFinite(bonus) || bonus < 0) {
            throw new IllegalArgumentException("Invalid bonus.");
        }

        this.bonus = bonus;
    }

    // Calculate total salary
    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}
