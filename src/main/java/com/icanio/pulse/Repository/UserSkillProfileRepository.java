package com.icanio.pulse.Repository;

import com.icanio.pulse.Model.UserSkillProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserSkillProfileRepository extends JpaRepository<com.icanio.pulse.Model.UserSkillProfile,Long> {
    Optional<UserSkillProfile> findByUserId(Long userId);

    boolean existsByUserId(Long id);
}
