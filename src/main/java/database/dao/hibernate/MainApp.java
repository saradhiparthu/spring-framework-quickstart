package database.dao.hibernate;

import database.dao.hibernate.entity.Employee;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateConfig.class);
        EmployeeService employeeService = context.getBean(EmployeeService.class);

        Employee emp = new Employee("Anirudh", "HR");
        employeeService.saveEmployee(emp);

        Employee fetchedEmployee = employeeService.getEmployeeById(emp.getId());
        System.out.println("Employee Found: " + fetchedEmployee.getName() + " - " + fetchedEmployee.getDepartment());

        context.close();
    }
}
