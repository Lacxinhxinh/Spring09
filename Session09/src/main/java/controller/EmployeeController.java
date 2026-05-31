package controller;

import dto.EmployeeCreateDTO;
import dto.response.ApiResponse;
import model.entity.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import service.EmployeeService;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Employee> createEmployee(
            @Valid @RequestBody EmployeeCreateDTO dto) {

        Employee employee =
                employeeService.createEmployee(dto);

        return new ApiResponse<>(
                "SUCCESS",
                "Tạo nhân viên thành công",
                employee
        );
    }
}
