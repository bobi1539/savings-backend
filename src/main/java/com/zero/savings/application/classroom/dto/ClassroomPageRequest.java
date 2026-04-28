package com.zero.savings.application.classroom.dto;

import com.zero.savings.application.shared.PageRequest;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class ClassroomPageRequest extends PageRequest {
    private String name;
}
