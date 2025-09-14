package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.AdminDetails;
import com.rcoem.sms.domain.entities.AdminInfo;
import org.springframework.stereotype.Component;

@Component
public class AdminMapper {
    public AdminDetails toDto(AdminInfo adminInfo) {
        return AdminDetails.builder()
                .id(adminInfo.getId())
                .username(adminInfo.getUsername())
                .email(adminInfo.getEmail())
                .password(adminInfo.getPassword())
                .role(adminInfo.getRole())
                .build();
    }

    public AdminInfo toEntity(AdminDetails adminDetails) {
        return AdminInfo.builder()
                .id(adminDetails.getId())
                .username(adminDetails.getUsername())
                .email(adminDetails.getEmail())
                .password(adminDetails.getPassword())
                .role(adminDetails.getRole())
                .build();
    }
}
