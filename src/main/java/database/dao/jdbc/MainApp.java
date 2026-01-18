package database.dao.jdbc;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(JDBCDataSourceConfig.class);

        EmployeeDAO employeeDAO = context.getBean(JdbcEmployeeDAOImpl.class);

        employeeDAO.saveEmployee(new Employee( 3, "Alice", "HR"));
        System.out.println("Employee: " + employeeDAO.getEmployeeById(1));

        context.close();
    }
}
