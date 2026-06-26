package com.icanio.pulse.Mapper;

import com.icanio.pulse.DTO.SkillProfileResponse;
import com.icanio.pulse.Model.UserSkillProfile;
import org.springframework.stereotype.Component;

@Component
public class SkillProfileMapper {

    public SkillProfileResponse toResponse(
            UserSkillProfile profile
    ) {

        if (profile == null) {
            return null;
        }

        return SkillProfileResponse.builder()
                .id(profile.getId())
                .primarySkills(profile.getPrimarySkills())
                .secondarySkills(profile.getSecondarySkills())
                .otherSkills(profile.getOtherSkills())
                .primarySkillExperienceYears(
                        profile.getPrimarySkillExperienceYears()
                )
                .build();
    }
}