package com.foodian.foodianapi.controller.login.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
public class KakaoUserResponse {
    private Long id;

    @JsonProperty("kakao_account")
    private Map<String, Object> kakaoAccount;

    private Map<String, Object> properties;

    public String getNickname() {
        if (properties == null) return null;
        Object nickname = properties.get("nickname");
        return nickname != null ? nickname.toString() : null;
    }

    public String getThumbnailUrl() {
        if (properties == null) return null;
        Object thumbnailImage = properties.get("thumbnail_image");
        return thumbnailImage != null ? thumbnailImage.toString() : null;
    }
}