package com.foodian.foodianapi.controller.setting;

import com.foodian.foodianapi.controller.setting.dto.SettingDto;
import com.foodian.foodianapi.model.Member;
import com.foodian.foodianapi.model.MemberSetting;
import com.foodian.foodianapi.service.member.MemberService;
import com.foodian.foodianapi.service.setting.SettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/setting")
@RequiredArgsConstructor
public class SettingController {
    private final MemberService memberService;
    private final SettingService settingService;

    @GetMapping("/member/{memberId}")
    public ResponseEntity<SettingDto> getSetting(@PathVariable long memberId) {
        Member member = memberService.getMemberById(memberId);

        if (member == null) {
            return ResponseEntity.badRequest().build();
        }

        MemberSetting memberSetting = settingService.getSettingByMemberId(memberId);

        if (memberSetting == null) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(SettingDto.convertEntityToDto(memberSetting));
    }

    @PostMapping("/member/{memberId}")
    public ResponseEntity<Void> saveSetting(@PathVariable long memberId, @RequestBody SettingDto settingDto) {
        Member member = memberService.getMemberById(memberId);

        if (member == null) {
            return ResponseEntity.badRequest().build();
        }

        settingService.saveSetting(settingDto.convertDtoToEntity(memberId));

        return ResponseEntity.ok().build();
    }
}
