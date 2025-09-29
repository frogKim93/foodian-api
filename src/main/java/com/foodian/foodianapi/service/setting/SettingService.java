package com.foodian.foodianapi.service.setting;

import com.foodian.foodianapi.model.MemberSetting;
import com.foodian.foodianapi.repository.MemberSettingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SettingService {
    private final MemberSettingRepository memberSettingRepository;

    public MemberSetting getSettingByMemberId(long memberId) {
        return memberSettingRepository.findByMember_Id(memberId);
    }

    public void saveSetting(MemberSetting memberSetting) {
        memberSettingRepository.save(memberSetting);
    }
}
