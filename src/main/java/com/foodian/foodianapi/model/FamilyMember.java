package com.foodian.foodianapi.model;

import com.foodian.foodianapi.constants.MemberRole;
import com.foodian.foodianapi.constants.MemberStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "family_member")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FamilyMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "family_id", nullable = false)
    private Family family;

    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column
    private MemberStatus status;

    @Column
    private MemberRole role;

    @Column
    private LocalDateTime joinedAt;

    @Column
    private LocalDateTime updatedAt;
}
