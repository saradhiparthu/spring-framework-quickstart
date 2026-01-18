package database.dao.hibernate;

import database.dao.hibernate.entity.Employee;

public interface EmployeeDAO {
    void saveEmployee(Employee employee);

    Employee getEmployeeById(int id);
}
