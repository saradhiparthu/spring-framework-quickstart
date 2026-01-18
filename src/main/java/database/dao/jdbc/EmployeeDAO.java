package database.dao.jdbc;

public interface EmployeeDAO {
    void saveEmployee(Employee employee);
    Employee getEmployeeById(int id);
}
