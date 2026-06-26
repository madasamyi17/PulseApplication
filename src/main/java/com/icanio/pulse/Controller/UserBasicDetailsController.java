package com.icanio.pulse.Controller;

import com.icanio.pulse.DTO.*;
import com.icanio.pulse.Service.UserBasicDetailsService;
import com.icanio.pulse.Utils.ResponseMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserBasicDetailsController {

    private final UserBasicDetailsService userBasicDetailsService;
    private final ResponseMapper responseMapper;


    @PostMapping
    public ApiResponse<UserResponse> createUser(
            @RequestBody @Valid CreateUserRequest request
    ) {

        UserResponse user =
                userBasicDetailsService.createUser(request);

        return responseMapper.success(
                "User created successfully",
                user
        );
    }



    @PutMapping("/{userId}")
    public ApiResponse<UserResponse> updateUser(
            @PathVariable Long userId,
            @Valid @RequestBody CreateUserRequest request
    ) {

        UserResponse user =
                userBasicDetailsService.updateUser(
                        userId,
                        request
                );

        return responseMapper.success(
                "User updated successfully",
                user
        );
    }



    @GetMapping("/{id}")
    public ApiResponse<UserDetailsResponse> getUserDetails(
            @PathVariable Long id
    ) {

        UserDetailsResponse userDetails =
                userBasicDetailsService.getUserDetails(id);


        return responseMapper.success(
                "User details fetched successfully",
                userDetails
        );
    }

}