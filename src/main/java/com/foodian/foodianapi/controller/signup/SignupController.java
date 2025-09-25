package com.foodian.foodianapi.controller.signup;

import com.foodian.foodianapi.controller.signup.dto.SignupDto;
import com.foodian.foodianapi.model.Member;
import com.foodian.foodianapi.service.member.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/signup")
@RequiredArgsConstructor
public class SignupController {
    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<Void> signup(@Valid @RequestBody SignupDto signupDto) {
        try {
            Member member = memberService.createMember(signupDto.convertToCreateMemberDto());

            if (member == null) {
                return ResponseEntity.internalServerError().build();
            }
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.ok().build();
    }
}
