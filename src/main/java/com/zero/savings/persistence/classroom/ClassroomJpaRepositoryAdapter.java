package com.zero.savings.persistence.classroom;

import com.zero.savings.domain.classroom.Classroom;
import com.zero.savings.domain.classroom.ClassroomFilter;
import com.zero.savings.domain.classroom.ClassroomRepository;
import com.zero.savings.domain.shared.pagination.PageQuery;
import com.zero.savings.domain.shared.pagination.PageResult;
import com.zero.savings.persistence.shared.pagination.PageMapper;
import com.zero.savings.persistence.shared.pagination.PageableFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@RequiredArgsConstructor
@Repository
class ClassroomJpaRepositoryAdapter implements ClassroomRepository {

    private final ClassroomJpaRepository repository;
    private final ClassroomJpaMapper mapper;

    @Override
    public PageResult<Classroom> findAll(ClassroomFilter filter, PageQuery pageQuery) {
        Specification<ClassroomJpaEntity> spec = ClassroomSpecification.byFilter(filter);
        Pageable pageable = PageableFactory.from(pageQuery);
        Page<ClassroomJpaEntity> page = repository.findAll(spec, pageable);
        return PageMapper.toPageResult(page, mapper::toDomain);
    }

    @Override
    public Optional<Classroom> findById(Integer id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }

    @Override
    public void create(Classroom classroom) {
        ClassroomJpaEntity entity = mapper.toNewEntity(classroom);
        repository.save(entity);
        classroom.setId(entity.getId());
    }

    @Override
    public void update(Classroom classroom) {
        ClassroomJpaEntity entity = repository.getReferenceById(classroom.getId());
        mapper.updateEntity(classroom, entity);
        repository.save(entity);
    }
}
