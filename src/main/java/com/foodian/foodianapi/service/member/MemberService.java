package com.foodian.foodianapi.service.member;

import com.foodian.foodianapi.model.Member;
import com.foodian.foodianapi.repository.MemberRepository;
import com.foodian.foodianapi.service.member.dto.CreateMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    public Member createMember(CreateMemberDto createMemberDto) {
        return memberRepository.save(createMemberDto.convertToModel());
    }
}
