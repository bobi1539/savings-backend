package com.zero.savings.application.classroom.interactor;

import com.zero.savings.application.classroom.dto.ClassroomResponse;
import com.zero.savings.application.classroom.dto.UpdateClassroomRequest;
import com.zero.savings.application.classroom.usecase.UpdateClassroomUseCase;
import com.zero.savings.domain.classroom.Classroom;
import com.zero.savings.domain.classroom.ClassroomRepository;
import com.zero.savings.domain.classroom.exception.ClassroomNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.Instant;

@RequiredArgsConstructor
@Component
public class UpdateClassroomInteractor implements UpdateClassroomUseCase {

    private final ClassroomRepository classroomRepository;
    private final Clock clock;

    @Override
    public ClassroomResponse execute(Integer id, UpdateClassroomRequest request) {
        Classroom classroom = findClassroomById(id);
        updateClassroom(request, classroom);
        return ClassroomResponse.fromClassroom(classroom);
    }

    private Classroom findClassroomById(Integer id) {
        return classroomRepository.findById(id).orElseThrow(ClassroomNotFoundException::new);
    }

    private void updateClassroom(UpdateClassroomRequest request, Classroom classroom) {
        classroom.setName(request.name());
        classroom.markUpdated(Instant.now(clock));
        classroomRepository.update(classroom);
    }
}
