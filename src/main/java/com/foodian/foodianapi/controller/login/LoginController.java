package com.foodian.foodianapi.controller.login;

import com.foodian.foodianapi.controller.login.dto.KakaoTokenResponse;
import com.foodian.foodianapi.controller.login.dto.KakaoUserResponse;
import com.foodian.foodianapi.controller.login.dto.UserResponse;
import com.foodian.foodianapi.controller.login.service.KakaoLoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {
    private final KakaoLoginService kakaoLoginService;

    @GetMapping
    public ResponseEntity<UserResponse> kakaoLogin(@RequestParam String code) {
        System.out.println(code);

        KakaoTokenResponse token = kakaoLoginService.exchangeCodeForToken(code);
        KakaoUserResponse user = kakaoLoginService.getUserInfo(token.getAccessToken());
        UserResponse response = UserResponse.builder()
            .id(user.getId())
            .nickname(user.getNickname())
            .thumbnailUrl(user.getThumbnailUrl())
            .build();

        return ResponseEntity.ok(response);
    }
}
