package com.zero.savings.persistence.classroom;

import com.zero.savings.domain.classroom.Classroom;
import org.springframework.stereotype.Component;

@Component
class ClassroomJpaMapper {

    Classroom toDomain(ClassroomJpaEntity entity) {
        Classroom classroom = new Classroom();
        classroom.setId(entity.getId());
        classroom.setName(entity.getName());
        classroom.setCreatedAt(entity.getCreatedAt());
        classroom.setUpdatedAt(entity.getUpdatedAt());
        return classroom;
    }

    ClassroomJpaEntity toNewEntity(Classroom classroom) {
        ClassroomJpaEntity entity = new ClassroomJpaEntity();
        entity.setName(classroom.getName());
        entity.setCreatedAt(classroom.getCreatedAt());
        entity.setUpdatedAt(classroom.getUpdatedAt());
        return entity;
    }

    void updateEntity(Classroom classroom, ClassroomJpaEntity entity) {
        entity.setName(classroom.getName());
        entity.setUpdatedAt(classroom.getUpdatedAt());
    }
}
