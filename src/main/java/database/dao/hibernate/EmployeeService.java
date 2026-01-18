package database.dao.hibernate;

import database.dao.hibernate.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EmployeeService {
    private final EmployeeDAO employeeDAO;

    @Autowired
    EmployeeService(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    @Transactional(readOnly = false)
    public void saveEmployee(Employee employee) {
        employeeDAO.saveEmployee(employee);
    }


    @Transactional(readOnly = true)
    public Employee getEmployeeById(int id) {
        return employeeDAO.getEmployeeById(id);
    }
}
