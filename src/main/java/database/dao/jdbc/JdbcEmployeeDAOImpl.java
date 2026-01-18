package database.dao.jdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;

@Repository
public class JdbcEmployeeDAOImpl extends JdbcDaoSupport implements EmployeeDAO {

    @Autowired
    public JdbcEmployeeDAOImpl(DataSource dataSource) {
        setDataSource(dataSource);
    }

    @Override
    public void saveEmployee(Employee employee) {
        String sql = "INSERT INTO employee (id, name, department) VALUES (?, ?, ?)";
        getJdbcTemplate().update(sql, employee.getId(), employee.getName(), employee.getDepartment());
    }

    @Override
    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        return getJdbcTemplate().queryForObject(sql, new EmployeeRowMapper(), id);
    }
}
