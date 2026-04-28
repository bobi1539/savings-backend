package com.zero.savings.persistence.classroom;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;

interface ClassroomJpaRepository extends JpaRepository<ClassroomJpaEntity, Integer> {

    Page<ClassroomJpaEntity> findAll(Specification<ClassroomJpaEntity> spec, Pageable pageable);

    boolean existsByName(String name);
}
