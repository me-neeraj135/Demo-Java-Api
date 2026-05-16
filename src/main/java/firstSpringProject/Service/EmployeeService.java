package firstSpringProject.Service;

import firstSpringProject.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto  getEmployeeById(Long employeeId);


   List<EmployeeDto> getAllEmployee();

    EmployeeDto updateEmployee(Long employeeId, EmployeeDto updaedEmployee);

    void deleteEmployee(Long employeeId);
}

