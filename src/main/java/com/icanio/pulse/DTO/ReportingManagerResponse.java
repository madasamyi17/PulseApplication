package com.icanio.pulse.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ReportingManagerResponse {

    private Long id;

    private String employeeCode;

    private String fullName;
}
