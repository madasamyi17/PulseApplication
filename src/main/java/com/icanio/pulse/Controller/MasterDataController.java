package com.icanio.pulse.Controller;

import com.icanio.pulse.DTO.ApiResponse;
import com.icanio.pulse.DTO.MasterDataResponse;
import com.icanio.pulse.DTO.ReportingManagerResponse;
import com.icanio.pulse.DTO.UserListResponse;
import com.icanio.pulse.Service.MasterDataService;
import com.icanio.pulse.Service.UserBasicDetailsService;
import com.icanio.pulse.Utils.ResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/datas")
@RequiredArgsConstructor
public class MasterDataController {

    private final ResponseMapper responseMapper;

    private final MasterDataService masterDataService;

    private final UserBasicDetailsService userBasicDetailsService;



    @GetMapping("/departments")
    public ApiResponse<List<MasterDataResponse>> getAllDepartments() {

        List<MasterDataResponse> departments =
                masterDataService.getAllDepartments();

        return responseMapper.success(
                "Departments fetched successfully",
                departments
        );
    }



    @GetMapping("/roles")
    public ApiResponse<List<MasterDataResponse>> getAllRoles() {

        List<MasterDataResponse> roles =
                masterDataService.getAllRoles();

        return responseMapper.success(
                "Roles fetched successfully",
                roles
        );
    }



    @GetMapping("/designations")
    public ApiResponse<List<MasterDataResponse>> getDesignationsByDepartment(
            @RequestParam Long departmentId
    ) {

        List<MasterDataResponse> designations =
                masterDataService.getDesignationsByDepartment(
                        departmentId
                );

        return responseMapper.success(
                "Designations fetched successfully",
                designations
        );
    }



    @GetMapping("/reporting-managers")
    public ApiResponse<List<ReportingManagerResponse>> getReportingManagers() {

        List<ReportingManagerResponse> managers =
                masterDataService.getReportingManagers();

        return responseMapper.success(
                "Reporting managers fetched successfully",
                managers
        );
    }



    @GetMapping
    public ApiResponse<Page<UserListResponse>> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long roleId
    ) {

        Page<UserListResponse> users =
                userBasicDetailsService.getUsers(
                        page,
                        size,
                        search,
                        roleId
                );


        return responseMapper.success(
                "Users fetched successfully",
                users
        );
    }
}