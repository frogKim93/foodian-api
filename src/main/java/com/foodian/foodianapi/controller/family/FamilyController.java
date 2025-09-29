package com.foodian.foodianapi.controller.family;

import com.foodian.foodianapi.model.Family;
import com.foodian.foodianapi.model.FamilyMember;
import com.foodian.foodianapi.model.Member;
import com.foodian.foodianapi.service.family.FamilyService;
import com.foodian.foodianapi.service.member.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/family")
@RequiredArgsConstructor
public class FamilyController {
    private final MemberService memberService;
    private final FamilyService familyService;

    @GetMapping
    public ResponseEntity<FamilyMember> getFamilyByMemberId(@RequestParam int memberId) {
        Member member = memberService.getMemberById(memberId);

        if (member == null) {
            return ResponseEntity.badRequest().build();
        }

        FamilyMember familyMember = familyService.getFamilyMemberByMember(member);

        if (familyMember == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(familyMember);
    }

    @PostMapping
    public ResponseEntity<Family> createFamily(@RequestParam int memberId) {
        Member member = memberService.getMemberById(memberId);

        if (member == null) {
            return ResponseEntity.badRequest().build();
        }

        FamilyMember familyMember = familyService.getFamilyMemberByMember(member);

        if (familyMember != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(familyMember.getFamily());
        }

        Family family = familyService.createFamily(member);
        familyService.setFamilyLeader(family, member);

        return ResponseEntity.ok(family);
    }

    @PostMapping("/join")
    public ResponseEntity<FamilyMember> joinFamilyByCode(@RequestParam int memberId, @RequestParam String code) {
        Member member = memberService.getMemberById(memberId);
        Family family = familyService.getFamilyByCode(code);

        if (member == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        if (family == null) {
            return ResponseEntity.badRequest().build();
        }

        FamilyMember familyMember = familyService.getFamilyMemberByMember(member);

        if (familyMember != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        familyMember = familyService.joinFamily(family, member);

        return ResponseEntity.ok(familyMember);
    }
}
