package com.zero.savings.delivery.web.classroom;

import com.zero.savings.application.classroom.dto.ClassroomPageRequest;
import com.zero.savings.application.classroom.dto.ClassroomResponse;
import com.zero.savings.application.classroom.dto.CreateClassroomRequest;
import com.zero.savings.application.classroom.dto.UpdateClassroomRequest;
import com.zero.savings.application.classroom.usecase.CreateClassroomUseCase;
import com.zero.savings.application.classroom.usecase.GetClassroomByIdUseCase;
import com.zero.savings.application.classroom.usecase.GetClassroomsUseCase;
import com.zero.savings.application.classroom.usecase.UpdateClassroomUseCase;
import com.zero.savings.application.shared.PageResponse;
import com.zero.savings.delivery.web.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/classrooms")
public class ClassroomController {

    private final GetClassroomsUseCase getClassrooms;
    private final GetClassroomByIdUseCase getById;
    private final CreateClassroomUseCase createClassroom;
    private final UpdateClassroomUseCase updateClassroom;

    @GetMapping
    public ApiResponse<PageResponse<ClassroomResponse>> getClassrooms(
            @RequestParam(required = false) String name,
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "10") int size
    ) {
        ClassroomPageRequest request = ClassroomPageRequest.builder()
                .name(name)
                .page(page)
                .size(size)
                .build();
        PageResponse<ClassroomResponse> response = getClassrooms.execute(request);
        return ApiResponse.success(ClassroomApiCode.GET_SUCCESS, response);
    }

    @GetMapping("/{id}")
    public ApiResponse<ClassroomResponse> getById(
            @PathVariable Integer id
    ) {
        ClassroomResponse response = getById.execute(id);
        return ApiResponse.success(ClassroomApiCode.GET_SUCCESS, response);
    }

    @PostMapping
    public ApiResponse<ClassroomResponse> create(
            @RequestBody @Valid CreateClassroomRequest request
    ) {
        ClassroomResponse response = createClassroom.execute(request);
        return ApiResponse.success(ClassroomApiCode.CREATE_SUCCESS, response);
    }

    @PutMapping("/{id}")
    public ApiResponse<ClassroomResponse> update(
            @PathVariable Integer id,
            @RequestBody @Valid UpdateClassroomRequest request
    ) {
        ClassroomResponse response = updateClassroom.execute(id, request);
        return ApiResponse.success(ClassroomApiCode.UPDATE_SUCCESS, response);
    }
}
