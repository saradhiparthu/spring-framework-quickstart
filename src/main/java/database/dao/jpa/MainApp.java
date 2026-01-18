package database.dao.jpa;

import database.dao.jpa.entity.Employee;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(JPAConfig.class);
        EmployeeService employeeService = context.getBean(EmployeeService.class);

        Employee emp = new Employee("Kushal", "HR");
        employeeService.saveEmployee(emp);

        Employee fetchedEmployee = employeeService.getEmployeeById(emp.getId());
        System.out.println("Employee Found: " + fetchedEmployee.getName() + " - " + fetchedEmployee.getDepartment());

        context.close();
    }
}
