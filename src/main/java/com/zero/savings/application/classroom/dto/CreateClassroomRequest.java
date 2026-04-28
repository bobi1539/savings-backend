package com.zero.savings.application.classroom.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateClassroomRequest(

        @NotBlank
        String name
) {
}
