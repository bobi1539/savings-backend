package com.zero.savings.application.classroom.dto;

import com.zero.savings.application.shared.pagination.PageRequest;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ClassroomPageRequest extends PageRequest {
    private String name;
}
