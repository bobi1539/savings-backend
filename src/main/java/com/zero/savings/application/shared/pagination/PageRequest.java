package com.zero.savings.application.shared.pagination;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public abstract class PageRequest {
    protected Integer page;
    protected Integer size;
}
