package com.icanio.pulse.Controller;


import com.icanio.pulse.DTO.*;
import com.icanio.pulse.Service.UserEductaionDetailsService;
import com.icanio.pulse.Utils.ResponseMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserEducationController {


    private final UserEductaionDetailsService userEductaionDetailsService;
    private final ResponseMapper responseMapper;



    @PostMapping("/{userId}/educations")
    public ApiResponse<List<EducationResponse>> addEducation(
            @PathVariable Long userId,
            @Valid @RequestBody List<EducationDto> request
    ) {

        List<EducationResponse> educations =
                userEductaionDetailsService.saveEducations(
                        userId,
                        request
                );


        return responseMapper.success(
                "Educations added successfully",
                educations
        );
    }



    @PutMapping("/{userId}/educations")
    public ApiResponse<List<EducationResponse>> saveEducations(
            @PathVariable Long userId,
            @Valid @RequestBody List<EducationDto> request
    ) {

        List<EducationResponse> educations =
                userEductaionDetailsService.saveEducations(
                        userId,
                        request
                );


        return responseMapper.success(
                "Educations updated successfully",
                educations
        );
    }

}