package com.icanio.pulse.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class UserSkillProfileDTO {

    @Size(min = 1, message = "At least one primary skill is required")
    private List<String> primarySkills;

    private List<String> secondarySkills;

    private List<String> otherSkills;

    @DecimalMin(
            value = "0.0",
            message = "Primary skill experience cannot be negative"
    )
    private Double primarySkillExperienceYears;

    @DecimalMin(
            value = "0.0",
            message = "Total experience cannot be negative"
    )
    private Double totalExperience;

    @Size(
            max = 2000,
            message = "Profile Summary cannot exceed 2000 characters"
    )
    private String profileSummary;

    private String linkedinUrl;

    private String githubUrl;

    private String portfolioUrl;
}