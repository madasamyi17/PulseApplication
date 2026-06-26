package com.icanio.pulse.DTO;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Long id;

    private String employeeCode;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String gender;

    private String role;

    private String designation;

    private String status;
}