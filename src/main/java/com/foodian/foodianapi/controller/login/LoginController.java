package com.foodian.foodianapi.controller.login;

import com.foodian.foodianapi.controller.login.dto.KakaoTokenResponse;
import com.foodian.foodianapi.controller.login.dto.KakaoUserResponse;
import com.foodian.foodianapi.controller.login.dto.LoginDto;
import com.foodian.foodianapi.controller.login.dto.UserResponse;
import com.foodian.foodianapi.controller.login.service.KakaoLoginService;
import com.foodian.foodianapi.model.Member;
import com.foodian.foodianapi.service.member.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {
    private final KakaoLoginService kakaoLoginService;
    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<UserResponse> login(@Valid @RequestBody LoginDto loginDto) {
        Member member;

        try {
            member = memberService.login(loginDto.getUsername(), loginDto.getPassword());
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        UserResponse response = UserResponse.builder()
                .id(member.getId())
                .nickname(member.getName())
                .username(member.getUsername())
                .thumbnailUrl(null)
                .build();

        return ResponseEntity.ok(response);
    }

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
