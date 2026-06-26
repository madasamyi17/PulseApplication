package com.icanio.pulse.Service;


import com.icanio.pulse.DTO.EducationDto;
import com.icanio.pulse.DTO.EducationResponse;
import com.icanio.pulse.Exception.ResourceNotFoundException;
import com.icanio.pulse.Mapper.EducationMapper;
import com.icanio.pulse.Model.User;
import com.icanio.pulse.Model.UserEducation;
import com.icanio.pulse.Repository.UserEducationRepository;
import com.icanio.pulse.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserEductaionDetailsService {

    private final UserRepository userRepository;
    private final UserEducationRepository userEducationRepository;
    private final EducationMapper educationMapper;

    public List<EducationResponse> saveEducations(Long userId, List<EducationDto> requests){

        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        // remove old education records
        userEducationRepository.deleteByUserId(userId);
        List<UserEducation> educations =
                requests.stream()
                        .map(request -> {

                            UserEducation education =
                                    new UserEducation();


                            education.setUser(user);

                            education.setEducationType(
                                    request.getEducationType()
                            );

                            education.setInstitutionName(
                                    request.getInstitutionName()
                            );

                            education.setUniversity(
                                    request.getUniversity()
                            );

                            education.setDegree(
                                    request.getDegree()
                            );

                            education.setPassingYear(
                                    request.getPassingYear()
                            );

                            education.setMarks(
                                    request.getMarks()
                            );

                            education.setPercentage(
                                    request.getPercentage()
                            );

                            education.setCgpa(
                                    request.getCgpa()
                            );

                            education.setCertificatePath(
                                    request.getCertificatePath()
                            );


                            return education;

                        })
                        .toList();

        List<UserEducation> saved =
                userEducationRepository.saveAll(educations);


        return saved.stream()
                .map(educationMapper::toResponse)
                .toList();
    }

}
