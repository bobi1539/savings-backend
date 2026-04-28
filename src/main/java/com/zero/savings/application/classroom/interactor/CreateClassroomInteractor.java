package com.zero.savings.application.classroom.interactor;

import com.zero.savings.application.classroom.dto.ClassroomResponse;
import com.zero.savings.application.classroom.dto.CreateClassroomRequest;
import com.zero.savings.application.classroom.usecase.CreateClassroomUseCase;
import com.zero.savings.domain.classroom.Classroom;
import com.zero.savings.domain.classroom.ClassroomRepository;
import com.zero.savings.domain.classroom.exception.ClassroomAlreadyExistException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.Instant;

@RequiredArgsConstructor
@Component
public class CreateClassroomInteractor implements CreateClassroomUseCase {

    private final ClassroomRepository classroomRepository;
    private final Clock clock;

    @Override
    public ClassroomResponse execute(CreateClassroomRequest request) {
        if (classroomRepository.existsByName(request.name())) {
            throw new ClassroomAlreadyExistException();
        }

        Classroom classroom = buildNewClassroomFromRequest(request);
        classroomRepository.create(classroom);
        return ClassroomResponse.fromClassroom(classroom);
    }

    private Classroom buildNewClassroomFromRequest(CreateClassroomRequest request) {
        Classroom classroom = new Classroom();
        classroom.setName(request.name());
        classroom.markCreated(Instant.now(clock));
        return classroom;
    }
}
