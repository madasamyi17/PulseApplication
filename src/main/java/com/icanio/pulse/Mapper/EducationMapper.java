package com.icanio.pulse.Mapper;

import com.icanio.pulse.DTO.EducationResponse;
import com.icanio.pulse.Model.UserEducation;
import org.springframework.stereotype.Component;

@Component
public class EducationMapper {

    public EducationResponse toResponse(
            UserEducation education
    ) {
        return EducationResponse.builder()
                .id(education.getId())
                .educationType(education.getEducationType())
                .institutionName(education.getInstitutionName())
                .university(education.getUniversity())
                .degree(education.getDegree())
                .passingYear(education.getPassingYear())
                .marks(education.getMarks())
                .percentage(education.getPercentage())
                .cgpa(education.getCgpa())
                .certificatePath(education.getCertificatePath())
                .build();
    }
}