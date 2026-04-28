package com.zero.savings.application.shared;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public abstract class PageRequest {
    protected Integer page;
    protected Integer size;
}
