package com.icanio.pulse.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class UserListResponse {

    private Long id;

    private String employeeCode;

    private String name;

    private Double totalExperience;

    private String designation;

    private Integer profileCompletion;
}
