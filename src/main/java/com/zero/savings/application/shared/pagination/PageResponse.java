package com.zero.savings.application.shared.pagination;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonPropertyOrder({
        "items",
        "page",
        "size",
        "totalElements",
        "totalPages",
})
public class PageResponse<T> {
    private List<T> items;
    private Integer page;
    private Integer size;
    private Long totalElements;
    private Integer totalPages;
}
