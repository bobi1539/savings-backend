package com.zero.savings.application.classroom.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.zero.savings.application.shared.base.AuditResponse;
import com.zero.savings.domain.classroom.Classroom;
import lombok.Getter;

@Getter
@JsonPropertyOrder({
        "id",
        "name",
        "audit",
})
public class ClassroomResponse {

    private final Integer id;
    private final String name;
    private final AuditResponse audit;

    private ClassroomResponse(
            Integer id,
            String name,
            AuditResponse audit
    ) {
        this.id = id;
        this.name = name;
        this.audit = audit;
    }

    public static ClassroomResponse fromClassroom(Classroom classroom) {
        return new ClassroomResponse(
                classroom.getId(),
                classroom.getName(),
                AuditResponse.fromAuditable(classroom)
        );
    }
}
