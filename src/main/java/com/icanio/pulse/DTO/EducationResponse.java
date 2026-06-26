package com.icanio.pulse.DTO;

import com.icanio.pulse.Enums.EducationType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EducationResponse {

    private Long id;

    private EducationType educationType;

    private String institutionName;

    private String university;

    private String degree;

    private Integer passingYear;

    private Double marks;

    private Double percentage;

    private Double cgpa;

    private String certificatePath;
}
