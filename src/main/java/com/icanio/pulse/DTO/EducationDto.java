package com.icanio.pulse.DTO;

import com.icanio.pulse.Enums.EducationType;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EducationDto {

    @NotNull(message = "Education Type is required")
    private EducationType educationType;

    @NotBlank(message = "Institution Name is required")
    @Size(max = 255, message = "Institution Name cannot exceed 255 characters")
    private String institutionName;

    private String university;

    private String degree;

    @NotNull(message = "Passing Year is required")
    @Min(value = 1950, message = "Invalid passing year")
    @Max(value = 2100, message = "Invalid passing year")
    private Integer passingYear;

    @DecimalMin(value = "0.0", message = "Marks cannot be negative")
    private Double marks;

    @DecimalMin(value = "0.0", message = "Percentage cannot be negative")
    @DecimalMax(value = "100.0", message = "Percentage cannot exceed 100")
    private Double percentage;

    @DecimalMin(value = "0.0", message = "CGPA cannot be negative")
    @DecimalMax(value = "10.0", message = "CGPA cannot exceed 10")
    private Double cgpa;

    private String certificatePath;
}