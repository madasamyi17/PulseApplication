package com.icanio.pulse.Utils;

import com.icanio.pulse.DTO.ApiResponse;
import org.springframework.stereotype.Component;

@Component
public class ResponseMapper {


    public <T> ApiResponse<T> success(
            String message,
            T data
    ) {

        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }
}
