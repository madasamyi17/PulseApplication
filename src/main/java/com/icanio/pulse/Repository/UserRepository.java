package com.icanio.pulse.Repository;

import com.icanio.pulse.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {
	boolean existsByEmployeeCode(String employeeCode);

	boolean existsByEmail(String email);

	boolean existsByPhone(String phone);

	Page<User> findByRoleId(Long roleId, Pageable pageable);

	Page<User> findByEmployeeCodeContainingIgnoreCaseOrFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
		String employeeCode,
		String firstName,
		String lastName,
		Pageable pageable
	);

			@Query("""
		SELECT u
		FROM User u
		WHERE u.role.id = :roleId
		AND (
			LOWER(u.employeeCode) LIKE LOWER(CONCAT('%', :search, '%'))
			OR LOWER(u.firstName) LIKE LOWER(CONCAT('%', :search, '%'))
			OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :search, '%'))
		)
		""")
			Page<User> findByRoleIdAndSearch(
					@Param("roleId") Long roleId,
					@Param("search") String search,
					Pageable pageable
			);

}
