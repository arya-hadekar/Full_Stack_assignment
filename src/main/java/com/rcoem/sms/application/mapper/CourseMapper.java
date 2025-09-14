package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.CourseDetails;
import com.rcoem.sms.domain.entities.CourseInfo;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {
    public CourseDetails toDto(CourseInfo courseInfo) {
        return CourseDetails.builder()
                .id(courseInfo.getId())
                .code(courseInfo.getCode())
                .name(courseInfo.getName())
                .department(courseInfo.getDepartment())
                .credits(courseInfo.getCredits())
                .build();
    }

    public CourseInfo toEntity(CourseDetails courseDetails) {
        return CourseInfo.builder()
                .id(courseDetails.getId())
                .code(courseDetails.getCode())
                .name(courseDetails.getName())
                .department(courseDetails.getDepartment())
                .credits(courseDetails.getCredits())
                .build();
    }
}
