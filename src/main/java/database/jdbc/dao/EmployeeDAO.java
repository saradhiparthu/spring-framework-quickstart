package database.jdbc.dao;


import java.util.List;

public interface EmployeeDAO {
    void createTable();
    void insertEmployee(Employee employee);
    Employee getEmployeeById(int id);
    List<Employee> getAllEmployees();
    void updateEmployee(Employee employee);
    void deleteEmployee(int id);
}