\# Employee Management System



A console-based Employee Management System developed using Java and MySQL. The project demonstrates object-oriented programming, database integration using JDBC, CRUD operations, input validation, and exception handling.



\## Features



\- Add, search, update, and delete employees.

\- Display all employees and their detailed information.

\- Support two employee types: Manager and Developer.

\- Calculate salaries based on bonuses and overtime payments.

\- Add, search, and display departments.

\- Assign employees to departments.

\- Prevent duplicate employee and department IDs.

\- Validate user input and handle exceptions.

\- Confirm employee deletion before execution.

\- Store employee and department information permanently in MySQL.



\## Technologies Used



\- Java

\- MySQL

\- JDBC

\- MySQL Connector/J

\- Apache Ant

\- NetBeans IDE

\- MySQL Workbench



\## Object-Oriented Programming Concepts



\- \*\*Encapsulation:\*\* Private attributes with getters and setters.

\- \*\*Inheritance:\*\* Manager and Developer classes extend the Employee class.

\- \*\*Abstraction:\*\* Abstract Employee class and Payable interface.

\- \*\*Polymorphism:\*\* Different salary calculations based on employee type.

\- \*\*Association:\*\* Employees can be assigned to departments.



\## Project Structure



```text

EmployeeManagementSystem/

├── src/

│   └── employee/management/system/

│       ├── Main.java

│       ├── Employee.java

│       ├── Manager.java

│       ├── Developer.java

│       ├── Payable.java

│       ├── Department.java

│       ├── EmployeeService.java

│       ├── DepartmentService.java

│       └── DatabaseConnection.java

├── nbproject/

├── screenshots/

├── build.xml

├── manifest.mf

├── schema.sql

├── .gitignore

├── LICENSE

└── README.md

```



The `lib/` directory is created locally during installation to store the MySQL Connector/J library.



\## Database Design



The system uses a relational MySQL database named `employee\_management` with two tables:



\- `employees`: Stores employee information, employee types, salary details, and department assignments.

\- `departments`: Stores department IDs and names.



The tables have a one-to-many relationship using a foreign key. Each department can have multiple employees, while each employee can belong to one department or remain unassigned.



\## Salary Calculation



\*\*Manager\*\*



Total Salary = Base Salary + Bonus



\*\*Developer\*\*



Total Salary = Base Salary + (Overtime Hours × Overtime Rate)



\## Getting Started



\### Prerequisites



\- Java Development Kit (JDK)

\- NetBeans IDE

\- MySQL Server 8.0.16 or later

\- MySQL Connector/J

\- MySQL Workbench or another MySQL client



\### Installation



1\. Download or clone this repository.

2\. Open MySQL Workbench and connect to your local MySQL server.

3\. Execute the `schema.sql` file to create the database and tables.

4\. Download MySQL Connector/J 26.10.0 from the \[official MySQL website](https://dev.mysql.com/downloads/connector/j/).

5\. Create a `lib` folder in the project root and place `mysql-connector-j-26.10.0.jar` inside it.

6\. Create an environment variable named `MYSQL\_PASSWORD` and set its value to your MySQL password.

7\. Open the project in NetBeans.

8\. Update the database connection settings in `DatabaseConnection.java` if necessary.

9\. Restart NetBeans if it was already running when the environment variable was configured.

10\. Run `Main.java`.



\## Database Configuration



The default database connection settings are:



| Setting | Value |

|---|---|

| Host | localhost |

| Port | 3306 |

| Database | employee\_management |

| Username | root |

| Password | `MYSQL\_PASSWORD` environment variable |



The database password is not stored directly in the source code.



For production environments, a dedicated database user with limited permissions is recommended.



\## Application Menu



```text

===== Employee Management System =====

1\. Add Employee

2\. Display All Employees

3\. Search Employee

4\. Update Employee

5\. Delete Employee

6\. Add Department

7\. Display All Departments

8\. Assign Employee to Department

0\. Exit

```



\## Screenshots



\### Main Menu



!\[Main Menu](screenshots/main-menu.png)



\### Add Employee



!\[Add Employee](screenshots/add-employee.png)



\### Display All Employees



!\[Display All Employees](screenshots/display-employees.png)



\### Search Employee



!\[Search Employee](screenshots/search-employee.png)



\### Update Employee



!\[Update Employee](screenshots/update-employee.png)



\### Delete Employee



!\[Delete Employee](screenshots/delete-employee.png)



\### Display Departments



!\[Display Departments](screenshots/departments.png)



\### Assign Employee to Department



!\[Assign Department](screenshots/assign-department.png)



\### MySQL Database



!\[MySQL Database](screenshots/database.png)



\## Future Improvements



\- Graphical user interface (GUI).

\- User authentication and role-based access control.

\- Advanced employee search and filtering.

\- Department update and deletion.

\- Employee reports and data export.

\- Automated unit and integration testing.



\## License



This project is licensed under the MIT License.



See the \[LICENSE](LICENSE) file for details.



\## Author



\*\*Ahmed Alnefaie\*\*



Computer Science Student at Umm Al-Qura University.



Developed as a personal portfolio project to demonstrate Java programming, object-oriented design, and relational database integration.

