package com.icanio.pulse.Service;

import com.icanio.pulse.DTO.*;
import com.icanio.pulse.Exception.ResourceNotFoundException;
import com.icanio.pulse.Mapper.SkillProfileMapper;
import com.icanio.pulse.Model.*;
import com.icanio.pulse.Repository.UserRepository;
import com.icanio.pulse.Repository.UserSkillProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserSkillService {

    private final UserRepository userRepository;
    private final UserSkillProfileRepository userSkillProfileRepository;
    private final SkillProfileMapper skillProfileMapper;

    public SkillProfileResponse saveSkillProfile(Long userId, UserSkillProfileDTO request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserSkillProfile profile =
                userSkillProfileRepository
                        .findByUserId(userId)
                        .orElse(new UserSkillProfile());

        profile.setUser(user);
        profile.setPrimarySkills(request.getPrimarySkills());
        profile.setSecondarySkills(request.getSecondarySkills());
        profile.setOtherSkills(request.getOtherSkills());
        profile.setPrimarySkillExperienceYears(request.getPrimarySkillExperienceYears());

        UserSkillProfile saved =
                userSkillProfileRepository.save(profile);

        return skillProfileMapper.toResponse(saved);
    }
}