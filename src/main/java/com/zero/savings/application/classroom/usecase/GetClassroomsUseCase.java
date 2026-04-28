package com.zero.savings.application.classroom.usecase;

import com.zero.savings.application.classroom.dto.ClassroomPageRequest;
import com.zero.savings.application.classroom.dto.ClassroomResponse;
import com.zero.savings.application.shared.pagination.PageResponse;

public interface GetClassroomsUseCase {

    PageResponse<ClassroomResponse> execute(ClassroomPageRequest request);
}
