package com.icanio.pulse.Repository;

import com.icanio.pulse.Model.Designation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DesignationRepository extends JpaRepository<Designation,Long> {
    List<Designation> findByDepartmentId(Long departmentId);
}
