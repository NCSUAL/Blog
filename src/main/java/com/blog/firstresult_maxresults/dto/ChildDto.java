package com.blog.firstresult_maxresults.dto;

import com.blog.firstresult_maxresults.domain.QChild;
import com.querydsl.core.annotations.QueryProjection;
import com.querydsl.core.types.ConstructorExpression;
import lombok.Getter;

@Getter
public final class ChildDto {

    private final Long id;

    private final String name;

    @QueryProjection
    public ChildDto(final Long id, final String name){
        this.id = id;
        this.name = name;
    }

    public static ConstructorExpression<ChildDto> of(final QChild qChild){
        return new QChildDto(qChild.id, qChild.name);
    }
}
