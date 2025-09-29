package com.foodian.foodianapi.controller.setting.dto;

import com.foodian.foodianapi.model.Member;
import com.foodian.foodianapi.model.MemberSetting;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class SettingDto {
    private Boolean isAlarmOn;
    private List<Integer> alarmDays;
    private List<String> storages;
    private String theme;

    public MemberSetting convertDtoToEntity(long memberId) {
        String alarmDaysText = "";

        for (int i = 0; i < alarmDays.size(); i++) {
            alarmDaysText += alarmDays.get(i);

            if (alarmDays.size() - 1 > i) {
                alarmDaysText += ",";
            }
        }

        String storagesText = "";

        for (int i = 0; i < storages.size(); i++) {
            storagesText += storages.get(i);

            if (storages.size() - 1 > i) {
                storagesText += ",";
            }
        }

        return MemberSetting.builder()
                .member(Member.builder()
                        .id(memberId)
                        .build())
                .IsAlarmOn(isAlarmOn)
                .alarmDays(alarmDaysText)
                .storages(storagesText)
                .theme(theme)
                .build();
    }

    public static SettingDto convertEntityToDto(MemberSetting entity) {
        List<Integer> alarmDays = new ArrayList<>();
        List<String> storages = new ArrayList<>();

        if (entity.getIsAlarmOn()) {
            String[] alarmDayTexts = entity.getAlarmDays().split(",");

            if (alarmDayTexts.length > 0) {
                for (int i = 0; i < alarmDayTexts.length; i++) {
                    alarmDays.add(Integer.parseInt(alarmDayTexts[i]));
                }
            }
        }

        String[] storageTexts = entity.getStorages().split(",");

        if (storageTexts.length > 0) {
            for (int i = 0; i < storageTexts.length; i++) {
                storages.add(storageTexts[i]);
            }
        }

        return SettingDto.builder()
                .isAlarmOn(entity.getIsAlarmOn())
                .alarmDays(alarmDays)
                .storages(storages)
                .theme(entity.getTheme())
                .build();
    }
}
