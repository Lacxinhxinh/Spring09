package controller;

import dto.DepartmentDTO;
import dto.response.ApiResponse;
import model.entity.Department;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import service.DepartmentService;

public ApiResponse<Department> createDepartment(
        @Valid @RequestBody DepartmentDTO dto) {

    Department department =
            departmentService.createDepartment(dto);

    return new ApiResponse<>(
            "SUCCESS",
            "Tạo phòng ban thành công",
            department
    );
}