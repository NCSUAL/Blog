package com.blog.firstresult_maxresults.dto;

import java.util.List;
import com.blog.firstresult_maxresults.domain.QChild;
import com.blog.firstresult_maxresults.domain.QParent;
import com.querydsl.core.annotations.QueryProjection;
import com.querydsl.core.group.GroupBy;
import com.querydsl.core.types.ConstructorExpression;

import lombok.Getter;

@Getter
public final class ParentDto {

    private final Long id;

    private final String name;

    private final List<ChildDto> childDtos; 

    @QueryProjection
    public ParentDto(final Long id, final String name,final List<ChildDto> childDtos){
        this.id = id;
        this.name = name;
        this.childDtos = childDtos;
    }

    public static ConstructorExpression<ParentDto> of(QParent qParent, QChild qChild){
        return new QParentDto(qParent.id, qParent.name, GroupBy.list(ChildDto.of(qChild)));
    }

}
