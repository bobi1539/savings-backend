package com.zero.savings.application.classroom.usecase;

import com.zero.savings.application.classroom.dto.ClassroomResponse;

public interface GetClassroomByIdUseCase {

    ClassroomResponse execute(Integer id);
}
