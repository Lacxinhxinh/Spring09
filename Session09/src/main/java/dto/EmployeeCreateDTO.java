package dto;

import com.sun.istack.NotNull;
import org.hibernate.annotations.processing.Pattern;

public class EmployeeCreateDTO {

    @NotBlank(message = "Tên nhân viên không được để trống")
    private String fullName;

    @Email(message = "Email không đúng định dạng")
    private String email;

    @Pattern(
            regexp = "^(03|05|07|08|09)[0-9]{8}$",
            message = "Số điện thoại không hợp lệ"
    )
    private String phone;

    @Min(
            value = 5000000,
            message = "Lương phải từ 5.000.000 trở lên"
    )
    private Long salary;

    @NotNull(message = "Phòng ban không được để trống")
    private Long departmentId;


}