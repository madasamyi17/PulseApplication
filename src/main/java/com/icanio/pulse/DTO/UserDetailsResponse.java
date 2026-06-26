package com.icanio.pulse.DTO;


import lombok.Data;

import java.util.List;

@Data
public class UserDetailsResponse {

    private UserResponse basicInfo;

    private List<EducationResponse> educations;

    private SkillProfileResponse skillProfile;
}