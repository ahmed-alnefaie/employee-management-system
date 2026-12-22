package employee.management.system;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Ahmed
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        EmployeeService service = new EmployeeService();
        DepartmentService departmentService = new DepartmentService();

        int choice;

        // Check database connection before starting the system
        try (Connection connection = DatabaseConnection.getConnection()) {

            System.out.println("Database connected successfully.");

        } catch (SQLException e) {

            System.out.println("Database connection failed.");
            System.out.println(e.getMessage());

            input.close();
            return;
        }

        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Add Department");
            System.out.println("7. Display All Departments");
            System.out.println("8. Assign Employee to Department");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            // Handle invalid menu input
            try {
                choice = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
                choice = -1;
                continue;
            }
            try {
                switch (choice) {

                    case 1:
                        System.out.println("1. Manager");
                        System.out.println("2. Developer");
                        System.out.print("Select employee type: ");
                        int type = input.nextInt();

                        if (type != 1 && type != 2) {
                            System.out.println("Invalid employee type.");
                            break;
                        }

                        System.out.print("Enter employee ID: ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Enter employee name: ");
                        String name = input.nextLine();

                        System.out.print("Enter base salary: ");
                        double baseSalary = input.nextDouble();

                        if (type == 1) {
                            System.out.print("Enter bonus: ");
                            double bonus = input.nextDouble();

                            Employee manager = new Manager(id, name, baseSalary, bonus);
                            service.addEmployee(manager);

                        } else {
                            System.out.print("Enter overtime hours: ");
                            int overtimeHours = input.nextInt();

                            System.out.print("Enter overtime rate: ");
                            double overtimeRate = input.nextDouble();

                            Employee developer = new Developer(id, name, baseSalary,
                                    overtimeHours, overtimeRate);
                            service.addEmployee(developer);
                        }

                        break;

                    case 2:
                        service.displayEmployees();
                        break;

                    case 3:
                        System.out.print("Enter employee ID: ");
                        int searchId = input.nextInt();

                        Employee result = service.searchEmployee(searchId);

                        if (result != null) {
                            System.out.println("Employee found.");
                            service.displayEmployeeDetails(result);
                        } else {
                            System.out.println("Employee not found.");
                        }

                        break;

                    case 4:
                        System.out.print("Enter employee ID: ");
                        int updateId = input.nextInt();
                        input.nextLine();

                        // Check if the employee exists
                        if (service.searchEmployee(updateId) != null) {

                            System.out.print("Enter new name: ");
                            String newName = input.nextLine();

                            System.out.print("Enter new base salary: ");
                            double newBaseSalary = input.nextDouble();

                            // Update employee information
                            service.updateEmployee(updateId, newName, newBaseSalary);

                        } else {
                            System.out.println("Employee not found.");
                        }

                        break;

                    case 5:
                        System.out.print("Enter employee ID: ");
                        int deleteId = input.nextInt();

                        if (service.searchEmployee(deleteId) == null) {
                            System.out.println("Employee not found.");
                            break;
                        }

                        System.out.print("Are you sure you want to delete this employee? (y/n): ");
                        String confirmation = input.next();

                        if (confirmation.equalsIgnoreCase("y")) {
                            service.deleteEmployee(deleteId);
                        } else {
                            System.out.println("Deletion cancelled.");
                        }

                        break;

                    case 6:
                        System.out.print("Enter department ID: ");
                        int departmentId = input.nextInt();
                        input.nextLine();

                        System.out.print("Enter department name: ");
                        String departmentName = input.nextLine();

                        Department department = new Department(departmentId, departmentName);
                        departmentService.addDepartment(department);

                        break;

                    case 7:
                        departmentService.displayDepartments();
                        break;

                    case 8:
                        System.out.print("Enter employee ID: ");
                        int assignEmployeeId = input.nextInt();

                        System.out.print("Enter department ID: ");
                        int assignDepartmentId = input.nextInt();

                        // Search for the department
                        Department selectedDepartment
                                = departmentService.searchDepartment(assignDepartmentId);

                        // Assign the employee to the department
                        service.assignDepartment(assignEmployeeId, selectedDepartment);

                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter the correct data type.");
                input.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }

        } while (choice != 0);

        input.close();
    }

}
