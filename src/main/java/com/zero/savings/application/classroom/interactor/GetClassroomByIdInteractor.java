package com.zero.savings.application.classroom.interactor;

import com.zero.savings.application.classroom.dto.ClassroomResponse;
import com.zero.savings.application.classroom.usecase.GetClassroomByIdUseCase;
import com.zero.savings.domain.classroom.Classroom;
import com.zero.savings.domain.classroom.ClassroomRepository;
import com.zero.savings.domain.classroom.exception.ClassroomNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class GetClassroomByIdInteractor implements GetClassroomByIdUseCase {

    private final ClassroomRepository classroomRepository;

    @Override
    public ClassroomResponse execute(Integer id) {
        Classroom classroom = classroomRepository.findById(id).orElseThrow(ClassroomNotFoundException::new);
        return ClassroomResponse.fromClassroom(classroom);
    }
}
