package com.zero.savings.persistence.classroom;

import com.zero.savings.persistence.shared.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = ClassroomJpaEntity.TABLE_NAME)
class ClassroomJpaEntity extends AuditableJpaEntity {

    public static final String TABLE_NAME = "classroom";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String FIELD_NAME = "name";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = COL_ID, nullable = false)
    private Integer id;

    @Column(name = COL_NAME, nullable = false, unique = true)
    private String name;
}
