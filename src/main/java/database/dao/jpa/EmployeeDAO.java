package database.dao.jpa;

import database.dao.jpa.entity.Employee;

public interface EmployeeDAO {
    void saveEmployee(Employee employee);

    Employee getEmployeeById(int id);
}
