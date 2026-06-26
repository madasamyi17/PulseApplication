package com.icanio.pulse.Repository;

import com.icanio.pulse.Model.UserEducation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserEducationRepository extends JpaRepository<UserEducation,Long> {
    List<UserEducation> findByUserId(Long userId);
    void deleteByUserId(Long userId);

    boolean existsByUserId(Long id);
}
