package com.zero.savings.application.classroom.interactor;

import com.zero.savings.application.classroom.dto.ClassroomPageRequest;
import com.zero.savings.application.classroom.dto.ClassroomResponse;
import com.zero.savings.application.classroom.usecase.GetClassroomsUseCase;
import com.zero.savings.application.shared.PageResponse;
import com.zero.savings.application.util.PageUtil;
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
        ClassroomFilter filter = new ClassroomFilter(request.getName());

        int page = PageUtil.resolvePageNumber(request.getPage());
        Integer size = request.getSize();
        PageQuery pageQuery = PageQuery.build(page, size);

        PageResult<Classroom> result = classroomRepository.findAll(filter, pageQuery);
        List<ClassroomResponse> items = result.items().stream().map(ClassroomResponse::fromClassroom).toList();

        PageResponse<ClassroomResponse> response = new PageResponse<>();
        response.setItems(items);
        response.setPage(request.getPage());
        response.setSize(size);
        response.setTotalElements(result.totalElements());
        response.setTotalPages(PageUtil.calculateTotalPages(result.totalElements(), size));
        return response;
    }
}
