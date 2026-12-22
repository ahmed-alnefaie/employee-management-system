package employee.management.system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Ahmed
 */
public class DepartmentService {

    // Search for a department by ID in the database
    public Department searchDepartment(int id) {

        String sql = "SELECT * FROM departments WHERE department_id = ?";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Department(
                            result.getInt("department_id"),
                            result.getString("department_name")
                    );
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Database search failed.", e);
        }

        return null;
    }

    // Add a new department to the database
    public void addDepartment(Department department) {

        if (searchDepartment(department.getDepartmentId()) != null) {
            System.out.println("Department ID already exists.");
            return;
        }

        String sql = "INSERT INTO departments (department_id, department_name) VALUES (?, ?)";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, department.getDepartmentId());
            statement.setString(2, department.getDepartmentName());

            statement.executeUpdate();

            System.out.println("Department added successfully.");

        } catch (SQLException e) {
            throw new IllegalStateException("Database insert failed.", e);
        }
    }

    // Display all departments from the database
    public void displayDepartments() {

        String sql = "SELECT * FROM departments ORDER BY department_id";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {

            boolean found = false;

            while (result.next()) {

                found = true;

                System.out.println("ID: " + result.getInt("department_id"));
                System.out.println("Name: " + result.getString("department_name"));
                System.out.println("--------------------");
            }

            if (!found) {
                System.out.println("No departments found.");
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Database display failed.", e);
        }
    }
}
