package com.icanio.pulse.Mapper;

import com.icanio.pulse.DTO.UserListResponse;
import com.icanio.pulse.DTO.UserResponse;
import com.icanio.pulse.Model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .employeeCode(user.getEmployeeCode())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .gender(user.getGender().name())
                .role(user.getRole().getName())
                .designation(user.getDesignation().getName())
                .status(user.getStatus().name())
                .build();
    }

    public UserListResponse toListResponse(User user, int profileCompletion) {
        return UserListResponse.builder()
                .id(user.getId())
                .employeeCode(user.getEmployeeCode())
                .name(user.getFirstName() + " " + user.getLastName())
                .totalExperience(user.getTotalExperience())
                .designation(user.getDesignation().getName())
                .profileCompletion(profileCompletion)
                .build();
    }
}
