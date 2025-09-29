package com.foodian.foodianapi.service.family;

import com.foodian.foodianapi.constants.MemberRole;
import com.foodian.foodianapi.constants.MemberStatus;
import com.foodian.foodianapi.model.Family;
import com.foodian.foodianapi.model.FamilyMember;
import com.foodian.foodianapi.model.Member;
import com.foodian.foodianapi.repository.FamilyMemberRepository;
import com.foodian.foodianapi.repository.FamilyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class FamilyService {
    private final FamilyRepository familyRepository;
    private final FamilyMemberRepository familyMemberRepository;

    public FamilyMember getFamilyMemberByMember(Member member) {
        return familyMemberRepository.findByMemberAndStatus(member, MemberStatus.ACTIVE);
    }

    public Family getFamilyByCode(String code) {
        return familyRepository.findByCode(code);
    }

    public Family createFamily(Member member) {
        Family family = Family.builder()
                .member(member)
                .createdAt(LocalDateTime.now())
                .code(generateCode())
                .build();

        return familyRepository.save(family);
    }

    public void setFamilyLeader(Family family, Member member) {
        FamilyMember familyMember = familyMemberRepository.findByFamilyAndRole(family, MemberRole.LEADER);

        if (familyMember == null) {
            familyMember = FamilyMember.builder()
                    .family(family)
                    .member(member)
                    .role(MemberRole.LEADER)
                    .joinedAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .status(MemberStatus.ACTIVE)
                    .build();
        } else if (!Objects.equals(familyMember.getMember().getId(), member.getId())) {
            familyMember.setRole(MemberRole.MEMBER);
            FamilyMember currentFamilyMember = familyMemberRepository.findByMemberAndStatus(member, MemberStatus.ACTIVE);

            if (currentFamilyMember == null) {
                currentFamilyMember = FamilyMember.builder()
                        .family(family)
                        .member(member)
                        .role(MemberRole.LEADER)
                        .joinedAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .status(MemberStatus.ACTIVE)
                        .build();
            } else {
                currentFamilyMember.setRole(MemberRole.LEADER);
                currentFamilyMember.setUpdatedAt(LocalDateTime.now());
            }

            familyMemberRepository.save(currentFamilyMember);
        }

        familyMember.setUpdatedAt(LocalDateTime.now());
        familyMemberRepository.save(familyMember);
    }

    public FamilyMember joinFamily(Family family, Member member) {
        FamilyMember familyMember = FamilyMember.builder()
                .family(family)
                .member(member)
                .role(MemberRole.MEMBER)
                .joinedAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .status(MemberStatus.ACTIVE)
                .build();

        return familyMemberRepository.save(familyMember);
    }

    private String generateCode() {
        final String CHAR_POOL = "abcdefghijklmnopqrstuvwxyz0123456789";
        final int LENGTH = 6;

        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(LENGTH);

        for (int i = 0; i < LENGTH; i++) {
            int index = random.nextInt(CHAR_POOL.length());
            sb.append(CHAR_POOL.charAt(index));
        }

        String code = sb.toString();
        Family family = familyRepository.findByCode(code);

        if (family != null) {
            code = generateCode();
        }

        return code;
    }
}
