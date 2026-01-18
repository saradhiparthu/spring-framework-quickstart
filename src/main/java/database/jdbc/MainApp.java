package database.jdbc;

import database.jdbc.config.DatabaseConfig;
import database.jdbc.dao.Employee;
import database.jdbc.dao.EmployeeDAO;
import database.jdbc.dao.EmployeeDAOImpl;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(DatabaseConfig.class);

        EmployeeDAO employeeDAO = context.getBean(EmployeeDAOImpl.class);

        // Creating table
        employeeDAO.createTable();

        // Inserting data
        employeeDAO.insertEmployee(new Employee(1, "John Doe", "Engineering"));
        employeeDAO.insertEmployee(new Employee(2, "Jane Smith", "Marketing"));

        // Fetch and Display
        System.out.println("Employee with ID 1: " + employeeDAO.getEmployeeById(1));

        System.out.println("All Employees: " + employeeDAO.getAllEmployees());

        // Update and Display
        employeeDAO.updateEmployee(new Employee(1, "John Doe", "Product Development"));
        System.out.println("Updated Employee: " + employeeDAO.getEmployeeById(1));

        // Delete and Display
        employeeDAO.deleteEmployee(2);
        System.out.println("All Employees after deletion: " + employeeDAO.getAllEmployees());

        context.close();
    }
}
