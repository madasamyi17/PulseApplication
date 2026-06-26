package com.icanio.pulse.Service;


import com.icanio.pulse.DTO.MasterDataResponse;
import com.icanio.pulse.DTO.ReportingManagerResponse;
import com.icanio.pulse.DTO.UserListResponse;
import com.icanio.pulse.Repository.DepartmentRepository;
import com.icanio.pulse.Repository.DesignationRepository;
import com.icanio.pulse.Repository.RoleRepository;
import com.icanio.pulse.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterDataService {
    private final DepartmentRepository departmentRepository;
    private final RoleRepository roleRepository;
    private final DesignationRepository designationRepository;
    private final UserRepository userRepository;
    private final UserBasicDetailsService userBasicDetailsService;

    public List<MasterDataResponse> getAllDepartments() {


        return departmentRepository.findAll()
                .stream()
                .map(department ->
                        new MasterDataResponse(
                                department.getId(),
                                department.getName()
                        )
                )
                .toList();
    }

    public List<MasterDataResponse> getAllRoles() {

        return roleRepository.findAll()
                .stream()
                .map(role ->
                        new MasterDataResponse(
                                role.getId(),
                                role.getName()
                        )
                )
                .toList();
    }

    public List<MasterDataResponse> getDesignationsByDepartment(Long departmentId) {

        return designationRepository.findByDepartmentId(departmentId)
                .stream()
                .map(designation ->
                        new MasterDataResponse(
                                designation.getId(),
                                designation.getName()
                        )
                )
                .toList();
    }
    public List<ReportingManagerResponse> getReportingManagers() {
//        #TODO: Generic Response Needed Implement It. Service Needed For This Controller
        return userRepository.findAll()
                .stream()
                .map(user ->
                        new ReportingManagerResponse(
                                user.getId(),
                                user.getEmployeeCode(),
                                user.getFirstName() + " " + user.getLastName()
                        )
                )
                .toList();
    }

    public Page<UserListResponse> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long roleId
    ) {

        return userBasicDetailsService.getUsers(page, size, search, roleId);
    }

}
