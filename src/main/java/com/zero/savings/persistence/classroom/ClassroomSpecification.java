package com.zero.savings.persistence.classroom;

import com.zero.savings.domain.classroom.ClassroomFilter;
import com.zero.savings.persistence.shared.specification.SpecificationUtils;
import org.springframework.data.jpa.domain.Specification;

public final class ClassroomSpecification {

    private ClassroomSpecification() {

    }

    static Specification<ClassroomJpaEntity> byFilter(ClassroomFilter filter) {
        return SpecificationUtils.stringLike(ClassroomJpaEntity.FIELD_NAME, filter.name());
    }
}
