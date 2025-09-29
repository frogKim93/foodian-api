package com.foodian.foodianapi.controller.member;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/member")
public class MemberController {
    @GetMapping
    public ResponseEntity<Void> getMembers() {
        return ResponseEntity.ok().build();
    }
}
