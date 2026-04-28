package com.zero.savings.application.classroom.usecase;

import com.zero.savings.application.classroom.dto.ClassroomResponse;
import com.zero.savings.application.classroom.dto.UpdateClassroomRequest;

public interface UpdateClassroomUseCase {

    ClassroomResponse execute(Integer id, UpdateClassroomRequest request);
}
