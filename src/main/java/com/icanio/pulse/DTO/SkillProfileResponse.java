package com.icanio.pulse.DTO;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SkillProfileResponse {

    private Long id;

    private List<String> primarySkills;

    private List<String> secondarySkills;

    private List<String> otherSkills;

    private Double primarySkillExperienceYears;
}