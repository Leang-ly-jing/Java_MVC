package service;

import dto.EmployeeCreateRequest;
import dto.EmployeeResponse;
import dto.EmployeeUpdateRequest;
import exceptions.EmployeeException;

import java.util.List;

public interface EmployeeService {

    // CRUD

    EmployeeResponse createEmployee(EmployeeCreateRequest request) throws EmployeeException;

    void deleteEmployeeById(Long id);

    EmployeeResponse updateEmployeeById(Long id, EmployeeCreateRequest request);

    List<EmployeeResponse> getAllEmployees() throws EmployeeException ;

    EmployeeResponse getEmployeeById(Long id) throws EmployeeException;

}
