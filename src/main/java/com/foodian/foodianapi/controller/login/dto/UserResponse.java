package com.foodian.foodianapi.controller.login.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String username;
    private String nickname;
    private String thumbnailUrl;
}
