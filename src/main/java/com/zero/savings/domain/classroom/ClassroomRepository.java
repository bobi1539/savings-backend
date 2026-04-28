package com.zero.savings.domain.classroom;

import com.zero.savings.domain.shared.pagination.PageQuery;
import com.zero.savings.domain.shared.pagination.PageResult;

import java.util.Optional;

public interface ClassroomRepository {

    PageResult<Classroom> findAll(ClassroomFilter filter, PageQuery pageQuery);

    Optional<Classroom> findById(Integer id);

    boolean existsByName(String name);

    void create(Classroom classroom);

    void update(Classroom classroom);
}
