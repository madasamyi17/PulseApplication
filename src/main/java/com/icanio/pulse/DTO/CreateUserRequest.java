package com.icanio.pulse.DTO;

import com.icanio.pulse.Enums.Gender;
import com.icanio.pulse.Enums.UserStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateUserRequest {

    @NotBlank(message = "Employee Code is required")
    @Size(max = 20, message = "Employee Code cannot exceed 20 characters")
    private String employeeCode;

    @NotBlank(message = "First Name is required")
    @Size(max = 100, message = "First Name cannot exceed 100 characters")
    private String firstName;

    @NotBlank(message = "Last Name is required")
    @Size(max = 100, message = "Last Name cannot exceed 100 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone Number is required")
    @Pattern(
            regexp = "^[0-9]{10,15}$",
            message = "Phone number must contain 10 to 15 digits"
    )
    private String phone;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "Date of Birth is required")
    private LocalDate dateOfBirth;

    @NotNull(message = "Hire Date is required")
    private LocalDate hireDate;

    @NotNull(message = "Status is required")
    private UserStatus status;

    @NotNull(message = "Role is required")
    private Long roleId;

    @NotNull(message = "Designation is required")
    private Long designationId;

    private Long managerId;
}