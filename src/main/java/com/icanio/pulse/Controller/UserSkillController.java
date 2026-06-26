package com.icanio.pulse.Controller;


import com.icanio.pulse.DTO.ApiResponse;
import com.icanio.pulse.DTO.SkillProfileResponse;
import com.icanio.pulse.DTO.UserSkillProfileDTO;
import com.icanio.pulse.Service.UserSkillService;
import com.icanio.pulse.Utils.ResponseMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserSkillController {


    private final UserSkillService userService;
    private final ResponseMapper responseMapper;



    @PostMapping("/{userId}/skill-profile")
    public ApiResponse<SkillProfileResponse> saveSkillProfile(
            @PathVariable Long userId,
            @Valid @RequestBody UserSkillProfileDTO request
    ) {

        SkillProfileResponse skillProfile =
                userService.saveSkillProfile(
                        userId,
                        request
                );


        return responseMapper.success(
                "Skill profile saved successfully",
                skillProfile
        );
    }



    @PutMapping("/{userId}/skill-profile")
    public ApiResponse<SkillProfileResponse> updateSkillProfile(
            @PathVariable Long userId,
            @Valid @RequestBody UserSkillProfileDTO request
    ) {

        SkillProfileResponse skillProfile =
                userService.saveSkillProfile(
                        userId,
                        request
                );


        return responseMapper.success(
                "Skill profile updated successfully",
                skillProfile
        );
    }

}