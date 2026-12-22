package employee.management.system;

/**
 *
 * @author Ahmed
 */
public class Department {

    private int departmentId;
    private String departmentName;

    // Constructor
    public Department(int departmentId, String departmentName) {
        setDepartmentId(departmentId);
        setDepartmentName(departmentName);
    }

    // Getters
    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    // Setters
    // Validate and set department ID
    public void setDepartmentId(int departmentId) {
        if (departmentId <= 0) {
            throw new IllegalArgumentException("Department ID must be positive.");
        }

        this.departmentId = departmentId;
    }

    // Validate and set department name
    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be empty.");
        }

        this.departmentName = departmentName;
    }
}
