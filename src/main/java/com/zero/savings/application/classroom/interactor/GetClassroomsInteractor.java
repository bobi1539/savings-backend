package com.zero.savings.application.classroom.interactor;

import com.zero.savings.application.classroom.dto.ClassroomPageRequest;
import com.zero.savings.application.classroom.dto.ClassroomResponse;
import com.zero.savings.application.classroom.usecase.GetClassroomsUseCase;
import com.zero.savings.application.shared.pagination.PageMapper;
import com.zero.savings.application.shared.pagination.PageResponse;
import com.zero.savings.application.shared.pagination.PaginationCalculator;
import com.zero.savings.domain.classroom.Classroom;
import com.zero.savings.domain.classroom.ClassroomFilter;
import com.zero.savings.domain.classroom.ClassroomRepository;
import com.zero.savings.domain.shared.pagination.PageQuery;
import com.zero.savings.domain.shared.pagination.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class GetClassroomsInteractor implements GetClassroomsUseCase {

    private final ClassroomRepository classroomRepository;

    @Override
    public PageResponse<ClassroomResponse> execute(ClassroomPageRequest request) {
        ClassroomFilter filter = toFilter(request);
        PageQuery pageQuery = PageMapper.toDomain(request);
        PageResult<Classroom> result = classroomRepository.findAll(filter, pageQuery);
        return toPageResponse(result, request);
    }

    private ClassroomFilter toFilter(ClassroomPageRequest request) {
        return new ClassroomFilter(request.getName());
    }

    private PageResponse<ClassroomResponse> toPageResponse(
            PageResult<Classroom> result,
            ClassroomPageRequest request
    ) {
        List<ClassroomResponse> items = result.items()
                .stream()
                .map(ClassroomResponse::fromClassroom)
                .toList();

        int size = request.getSize();
        long totalElements = result.totalElements();

        PageResponse<ClassroomResponse> response = new PageResponse<>();
        response.setItems(items);
        response.setPage(request.getPage());
        response.setSize(size);
        response.setTotalElements(totalElements);
        response.setTotalPages(PaginationCalculator.calculateTotalPages(totalElements, size));

        return response;
    }
}
