package com.foodian.foodianapi.service.member.dto;

import com.foodian.foodianapi.model.Member;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CreateMemberDto {
    private String username;
    private String password;
    private String name;
    private String socialProvider;

    public Member convertToModel() {
        return Member
                .builder()
                .username(username)
                .password(password)
                .name(name)
                .socialProvider(socialProvider)
                .build();
    }
}
