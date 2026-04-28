package com.zero.savings.application.classroom.usecase;

import com.zero.savings.application.classroom.dto.ClassroomResponse;
import com.zero.savings.application.classroom.dto.CreateClassroomRequest;

public interface CreateClassroomUseCase {

    ClassroomResponse execute(CreateClassroomRequest request);
}
