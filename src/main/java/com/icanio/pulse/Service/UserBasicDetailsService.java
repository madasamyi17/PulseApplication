package com.icanio.pulse.Service;

import com.icanio.pulse.DTO.*;
import com.icanio.pulse.Exception.DuplicateResourceException;
import com.icanio.pulse.Exception.ResourceNotFoundException;
import com.icanio.pulse.Mapper.EducationMapper;
import com.icanio.pulse.Mapper.SkillProfileMapper;
import com.icanio.pulse.Mapper.UserMapper;
import com.icanio.pulse.Model.*;
import com.icanio.pulse.Repository.*;
import com.icanio.pulse.Utils.UserHelperMethods;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserBasicDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final DesignationRepository designationRepository;
    private final UserEducationRepository userEducationRepository;
    private final UserSkillProfileRepository userSkillProfileRepository;
    private final UserMapper userMapper;
    private final EducationMapper educationMapper;
    private final SkillProfileMapper skillProfileMapper;

    public UserResponse createUser(CreateUserRequest request) {
        System.out.println(request);
        if (userRepository.existsByEmployeeCode(request.getEmployeeCode())) {
            throw new DuplicateResourceException(
                    "Employee Code already exists"
            );
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists"
            );
        }

        if (userRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException(
                    "Phone Number already exists"
            );
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        Designation designation = designationRepository.findById(request.getDesignationId())
                .orElseThrow(() -> new ResourceNotFoundException("Designation not found"));

        User manager = null;

        if (request.getManagerId() != null) {
            manager = userRepository.findById(request.getManagerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Manager not found"));
        }

        User user = new User();

        user.setEmployeeCode(request.getEmployeeCode());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setGender(request.getGender());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setHireDate(request.getHireDate());
        user.setStatus(request.getStatus());

        user.setRole(role);
        user.setDesignation(designation);
        user.setManager(manager);
        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }

    public UserResponse updateUser(Long userId, CreateUserRequest request) {


        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );


        // unique checks

        if (!user.getEmployeeCode().equals(request.getEmployeeCode())
                && userRepository.existsByEmployeeCode(request.getEmployeeCode())) {

            throw new DuplicateResourceException(
                    "Employee Code already exists"
            );
        }


        if (!user.getEmail().equals(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already exists"
            );
        }


        if (!user.getPhone().equals(request.getPhone())
                && userRepository.existsByPhone(request.getPhone())) {

            throw new DuplicateResourceException(
                    "Phone Number already exists"
            );
        }



        Role role =
                roleRepository.findById(request.getRoleId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Role not found")
                        );


        Designation designation =
                designationRepository.findById(request.getDesignationId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Designation not found")
                        );


        User manager = null;

        if(request.getManagerId()!=null){

            manager = userRepository.findById(request.getManagerId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Manager not found")
                    );
        }



        // overwrite existing object

        user.setEmployeeCode(request.getEmployeeCode());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setGender(request.getGender());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setHireDate(request.getHireDate());
        user.setStatus(request.getStatus());

        user.setRole(role);
        user.setDesignation(designation);
        user.setManager(manager);


        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    @Transactional(readOnly = true)
    public UserDetailsResponse getUserDetails(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id : " + userId
                        ));

        List<UserEducation> educations =
                userEducationRepository.findByUserId(userId);

        UserSkillProfile skillProfile =
                userSkillProfileRepository.findByUserId(userId)
                        .orElse(null);

        UserResponse userResponse = userMapper.toResponse(user);

        List<EducationResponse> educationResponses =
                educations.stream()
                        .map(educationMapper::toResponse)
                        .toList();

        SkillProfileResponse skillProfileResponse = skillProfileMapper.toResponse(skillProfile);

        UserDetailsResponse response =
                new UserDetailsResponse();

        response.setBasicInfo(userResponse);
        response.setEducations(educationResponses);
        response.setSkillProfile(skillProfileResponse);

        return response;
    }


    @Transactional(readOnly = true)
    public Page<UserListResponse> getUsers(
            int page,
            int size,
            String search,
            Long roleId) {

        Pageable pageable = PageRequest.of(page, size);
        Page<User> users;

        if (search == null && roleId == null) {

            users = userRepository.findAll(pageable);

        } else if (roleId != null && search == null) {

            users = userRepository.findByRoleId(
                    roleId,
                    pageable
            );

        } else if (roleId == null) {

            users = userRepository
                    .findByEmployeeCodeContainingIgnoreCaseOrFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                            search,
                            search,
                            search,
                            pageable
                    );

        } else {

            users = userRepository.findByRoleIdAndSearch(
                    roleId,
                    search,
                    pageable
            );
        }


        return users.map(user -> {

            boolean hasEducation =
                    userEducationRepository.existsByUserId(user.getId());

            boolean hasSkills =
                    userSkillProfileRepository.existsByUserId(user.getId());

            int profileCompletion =
                    UserHelperMethods.calculateProfileCompletion(
                            hasEducation,
                            hasSkills
                    );


            return userMapper.toListResponse(
                    user,
                    profileCompletion
            );

        });
    }
}
