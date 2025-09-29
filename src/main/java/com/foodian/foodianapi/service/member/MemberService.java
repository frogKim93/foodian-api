package com.foodian.foodianapi.service.member;

import com.foodian.foodianapi.model.Member;
import com.foodian.foodianapi.repository.MemberRepository;
import com.foodian.foodianapi.service.member.dto.CreateMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public Member createMember(CreateMemberDto createMemberDto) {
        Member member = createMemberDto.convertToModel();
        member.setPassword(passwordEncoder.encode(member.getPassword()));

        return memberRepository.save(member);
    }

    public Member login(String username, String rawPassword) {
        Member member = memberRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 아이디입니다."));

        if (!passwordEncoder.matches(rawPassword, member.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        return member;
    }

    public Member getMemberById(long memberId) {
        return memberRepository.findById(memberId).get();
    }
}
