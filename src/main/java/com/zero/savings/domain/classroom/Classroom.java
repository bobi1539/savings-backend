package com.zero.savings.domain.classroom;

import com.zero.savings.domain.shared.base.Auditable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Classroom extends Auditable {

    private Integer id;
    private String name;
}
