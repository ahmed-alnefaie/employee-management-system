package employee.management.system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

/**
 *
 * @author Ahmed
 */
public class EmployeeService {

    // Add a new employee to the database
    public void addEmployee(Employee employee) {

        if (searchEmployee(employee.getId()) != null) {
            System.out.println("Employee ID already exists.");
            return;
        }

        String sql = "INSERT INTO employees "
                + "(employee_id, employee_name, base_salary, employee_type, "
                + "bonus, overtime_hours, overtime_rate, department_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            // Set common employee information
            statement.setInt(1, employee.getId());
            statement.setString(2, employee.getName());
            statement.setDouble(3, employee.getBaseSalary());

            // Set employee type and salary details
            if (employee instanceof Manager) {

                Manager manager = (Manager) employee;

                statement.setString(4, "Manager");
                statement.setDouble(5, manager.getBonus());
                statement.setInt(6, 0);
                statement.setDouble(7, 0);

            } else if (employee instanceof Developer) {

                Developer developer = (Developer) employee;

                statement.setString(4, "Developer");
                statement.setDouble(5, 0);
                statement.setInt(6, developer.getOvertimeHours());
                statement.setDouble(7, developer.getOvertimeRate());

            } else {
                throw new IllegalArgumentException("Invalid employee type.");
            }

            // Set department information
            if (employee.getDepartment() != null) {
                statement.setInt(8,
                        employee.getDepartment().getDepartmentId());
            } else {
                statement.setNull(8, Types.INTEGER);
            }

            statement.executeUpdate();

            System.out.println("Employee added successfully.");

        } catch (SQLException e) {
            throw new IllegalStateException("Database insert failed.", e);
        }
    }

    // Display all employees from the database
    public void displayEmployees() {

        String sql = "SELECT * FROM employees ORDER BY employee_id";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {

            boolean found = false;

            while (result.next()) {

                found = true;

                Employee employee = createEmployeeFromResult(result);

                displayEmployeeDetails(employee);
            }

            if (!found) {
                System.out.println("No employees found.");
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Database display failed.", e);
        }
    }

    // Search for an employee by ID in the database
    public Employee searchEmployee(int id) {

        String sql = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return createEmployeeFromResult(result);
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Database search failed.", e);
        }

        return null;
    }

    // Update employee information in the database
    public void updateEmployee(int id, String name, double baseSalary) {

        Employee employee = searchEmployee(id);

        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        // Validate employee information before updating
        employee.updateInformation(name, baseSalary);

        String sql = "UPDATE employees "
                + "SET employee_name = ?, base_salary = ? "
                + "WHERE employee_id = ?";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, employee.getName());
            statement.setDouble(2, employee.getBaseSalary());
            statement.setInt(3, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Employee updated successfully.");
            } else {
                System.out.println("Employee not found.");
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Database update failed.", e);
        }
    }

    // Delete an employee from the database
    public void deleteEmployee(int id) {

        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("Employee not found.");
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Database delete failed.", e);
        }
    }

    // Assign an employee to a department in the database
    public void assignDepartment(int employeeId, Department department) {

        if (department == null) {
            System.out.println("Department not found.");
            return;
        }

        String sql = "UPDATE employees "
                + "SET department_id = ? "
                + "WHERE employee_id = ?";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, department.getDepartmentId());
            statement.setInt(2, employeeId);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Department assigned successfully.");
            } else {
                System.out.println("Employee not found.");
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Database assignment failed.", e);
        }
    }

    // Display detailed employee information
    public void displayEmployeeDetails(Employee employee) {

        System.out.println("ID: " + employee.getId());
        System.out.println("Name: " + employee.getName());

        // Display employee type and salary details
        if (employee instanceof Manager) {
            Manager manager = (Manager) employee;

            System.out.println("Type: Manager");
            System.out.println("Bonus: " + manager.getBonus());

        } else if (employee instanceof Developer) {
            Developer developer = (Developer) employee;

            System.out.println("Type: Developer");
            System.out.println("Overtime Hours: " + developer.getOvertimeHours());
            System.out.println("Overtime Rate: " + developer.getOvertimeRate());
        }

        System.out.println("Base Salary: " + employee.getBaseSalary());
        System.out.println("Total Salary: " + employee.calculateSalary());

        // Display department information
        if (employee.getDepartment() != null) {
            System.out.println("Department: "
                    + employee.getDepartment().getDepartmentName());
        } else {
            System.out.println("Department: Not assigned");
        }

        System.out.println("--------------------");
    }

    // Convert a database record into an Employee object
    private Employee createEmployeeFromResult(ResultSet result)
            throws SQLException {

        int id = result.getInt("employee_id");
        String name = result.getString("employee_name");
        double baseSalary = result.getDouble("base_salary");
        String type = result.getString("employee_type");

        Employee employee;

        // Create the correct employee type
        if (type.equals("Manager")) {

            double bonus = result.getDouble("bonus");

            employee = new Manager(id, name, baseSalary, bonus);

        } else if (type.equals("Developer")) {

            int overtimeHours = result.getInt("overtime_hours");
            double overtimeRate = result.getDouble("overtime_rate");

            employee = new Developer(
                    id, name, baseSalary, overtimeHours, overtimeRate
            );

        } else {
            throw new IllegalStateException("Invalid employee type.");
        }

        // Read the employee's department
        int departmentId = result.getInt("department_id");

        if (!result.wasNull()) {

            DepartmentService departmentService = new DepartmentService();

            Department department
                    = departmentService.searchDepartment(departmentId);

            employee.setDepartment(department);
        }

        return employee;
    }
}
