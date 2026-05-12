package repository;

import database.EmployeeDb;
import model.Employee;

import java.util.List;

public class EmployeeRepository {

    private final EmployeeDb employeeDb;

    public EmployeeRepository(EmployeeDb employeeDb) {
        this.employeeDb = employeeDb;
    }

    public void save(Employee employee) {
        employeeDb.data().add(employee);
    }

    public List<Employee> findAll() {
        return employeeDb.data();
    }

    public boolean existsById(Long id) {
        return employeeDb.data()
                .stream()
                .anyMatch(emp -> emp.getId().equals(id));
    }

}
