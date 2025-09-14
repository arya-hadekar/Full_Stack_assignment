package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.TeacherDetails;
import com.rcoem.sms.domain.entities.TeacherInfo;
import org.springframework.stereotype.Component;

@Component
public class TeacherMapper {
    public TeacherDetails toDto(TeacherInfo teacherInfo) {
        return TeacherDetails.builder()
                .id(teacherInfo.getId())
                .name(teacherInfo.getName())
                .email(teacherInfo.getEmail())
                .department(teacherInfo.getDepartment())
                .subject(teacherInfo.getSubject())
                .mobileNumber(teacherInfo.getMobileNumber())
                .build();
    }

    public TeacherInfo toEntity(TeacherDetails teacherDetails) {
        return TeacherInfo.builder()
                .id(teacherDetails.getId())
                .name(teacherDetails.getName())
                .email(teacherDetails.getEmail())
                .department(teacherDetails.getDepartment())
                .subject(teacherDetails.getSubject())
                .mobileNumber(teacherDetails.getMobileNumber())
                .build();
    }
}
