package repository;

import config.DbConnection;
import database.EmployeeDb;
import model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

//    private final EmployeeDb employeeDb;
//
//    public EmployeeRepository(EmployeeDb employeeDb) {
//        this.employeeDb = employeeDb;
//    }
//
//    public void save(Employee employee) {
//        employeeDb.data().add(employee);
//    }
//
//    public List<Employee> findAll() {
//        return employeeDb.data();
//    }
//
//    public boolean existsById(Long id) {
//        return employeeDb.data()
//                .stream()
//                .anyMatch(emp -> emp.getId().equals(id));
//    }


    public List<Employee> findAll() {
        List<Employee> emps = new ArrayList<>();

        String sql = "select * from employees";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Employee singleRecord = new Employee();
                singleRecord.setId(resultSet.getLong("id"));
                singleRecord.setFirstName(resultSet.getString("first_name"));
                singleRecord.setLastName(resultSet.getString("last_name"));
                singleRecord.setSalary(resultSet.getDouble("salary"));
                singleRecord.setHireDate(
                        resultSet.getDate("hire_date").toLocalDate()
                );

                emps.add(singleRecord);
            }

            return emps;

        } catch (SQLException e) {
            System.out.println("Error find all.");
        }

        return null;

    }

    public Employee save(Employee employee) {

        String sql = """
                insert into employees (first_name, last_name, salary, hire_date)
                values (?, ?, ?, ?) returning *;
                """;
        Employee singleRecord = new Employee();

        try (Connection conn = DbConnection.getConnection();
        PreparedStatement pts = conn.prepareStatement(sql)) {
            pts.setString(1, employee.getFirstName());
            pts.setString(2, employee.getLastName());
            pts.setDouble(3, employee.getSalary());
            pts.setDate(4, Date.valueOf(employee.getHireDate()));

            try (ResultSet rs = pts.executeQuery()) {
                if (rs.next()) {
                    singleRecord.setId(rs.getLong("id"));
                    singleRecord.setFirstName(rs.getString("first_name"));
                    singleRecord.setLastName(rs.getString("last_name"));
                    singleRecord.setSalary(rs.getDouble("salary"));
                    singleRecord.setHireDate(
                            rs.getDate("hire_date").toLocalDate()
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error insert data");
        }

        return singleRecord;

    }
    public Employee findById(Long id) {
        String sql = "select * from employees where id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pts = conn.prepareStatement(sql)) {

            pts.setLong(1, id);

            try (ResultSet rs = pts.executeQuery()) {
                if (rs.next()) {
                    Employee emp = new Employee();
                    emp.setId(rs.getLong("id"));
                    emp.setFirstName(rs.getString("first_name"));
                    emp.setLastName(rs.getString("last_name"));
                    emp.setSalary(rs.getDouble("salary"));
                    emp.setHireDate(rs.getDate("hire_date").toLocalDate());
                    return emp;
                }
            }

        } catch (SQLException e) {
            System.out.println("Employee not found!!!!");
        }
        return null;
    }

    public int deleteById(Long id) {
        String sql = "delete from employees where id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pts = conn.prepareStatement(sql)) {

            pts.setLong(1, id);
            return pts.executeUpdate(); // returns 1 if deleted, 0 if not found

        } catch (SQLException e) {
            System.out.println("delete employee fail!!!!");
        }
        return 0;
    }

    public Employee update(Employee employee) {
        String sql = """
            update employees
            set first_name = ?, last_name = ?, salary = ?, hire_date = ?
            where id = ?
            returning *;
            """;

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pts = conn.prepareStatement(sql)) {

            pts.setString(1, employee.getFirstName());
            pts.setString(2, employee.getLastName());
            pts.setDouble(3, employee.getSalary());
            pts.setDate(4, Date.valueOf(employee.getHireDate()));
            pts.setLong(5, employee.getId());

            try (ResultSet rs = pts.executeQuery()) {
                if (rs.next()) {
                    Employee updated = new Employee();
                    updated.setId(rs.getLong("id"));
                    updated.setFirstName(rs.getString("first_name"));
                    updated.setLastName(rs.getString("last_name"));
                    updated.setSalary(rs.getDouble("salary"));
                    updated.setHireDate(rs.getDate("hire_date").toLocalDate());
                    return updated;
                }
            }

        } catch (SQLException e) {
            System.out.println("update employee fail!!!");
        }
        return null;
    }


}
