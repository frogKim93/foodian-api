package com.foodian.foodianapi.repository;

import com.foodian.foodianapi.model.MemberSetting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberSettingRepository extends JpaRepository<MemberSetting, Long> {
    MemberSetting findByMember_Id(Long memberId);
}
