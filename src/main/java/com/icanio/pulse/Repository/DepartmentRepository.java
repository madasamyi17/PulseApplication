package com.icanio.pulse.Repository;

import com.icanio.pulse.Model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Long> {
}
