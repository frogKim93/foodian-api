package com.foodian.foodianapi.repository;

import com.foodian.foodianapi.constants.MemberRole;
import com.foodian.foodianapi.constants.MemberStatus;
import com.foodian.foodianapi.model.Family;
import com.foodian.foodianapi.model.FamilyMember;
import com.foodian.foodianapi.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FamilyMemberRepository extends JpaRepository<FamilyMember, Long> {
    FamilyMember findByMemberAndStatus(Member member, MemberStatus status);
    FamilyMember findByFamilyAndRole(Family family, MemberRole role);
}
