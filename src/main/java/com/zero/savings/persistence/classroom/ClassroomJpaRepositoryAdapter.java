package com.zero.savings.persistence.classroom;

import com.zero.savings.domain.classroom.Classroom;
import com.zero.savings.domain.classroom.ClassroomFilter;
import com.zero.savings.domain.classroom.ClassroomRepository;
import com.zero.savings.domain.shared.PageQuery;
import com.zero.savings.domain.shared.PageResult;
import com.zero.savings.persistence.util.SpecificationUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
class ClassroomJpaRepositoryAdapter implements ClassroomRepository {

    private final ClassroomJpaRepository repository;
    private final ClassroomJpaMapper mapper;

    @Override
    public PageResult<Classroom> findAll(ClassroomFilter filter, PageQuery pageQuery) {

        Specification<ClassroomJpaEntity> spec = SpecificationUtil
                .stringLike(ClassroomJpaEntity.FIELD_NAME, filter.name());

        Pageable pageable = PageRequest.of(pageQuery.getPage(), pageQuery.getSize());

        Page<ClassroomJpaEntity> page = repository.findAll(spec, pageable);
        List<Classroom> items = page.getContent().stream().map(mapper::toDomain).toList();

        return new PageResult<>(items, page.getTotalElements());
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
