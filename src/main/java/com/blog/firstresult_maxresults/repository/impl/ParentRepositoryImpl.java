package com.blog.firstresult_maxresults.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import com.blog.firstresult_maxresults.repository.custom.ParentRepositoryCustom;
import com.blog.firstresult_maxresults.repository.custom.ParentRepositoryQueryDsl;
import com.querydsl.core.group.GroupBy;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

import com.blog.firstresult_maxresults.domain.Parent;
import com.blog.firstresult_maxresults.dto.ParentDto;

import static com.blog.firstresult_maxresults.domain.QChild.*;
import static com.blog.firstresult_maxresults.domain.QParent.*;

@Repository
@RequiredArgsConstructor
public class ParentRepositoryImpl implements ParentRepositoryCustom, ParentRepositoryQueryDsl{

    @Qualifier("firstresult_maxresults_em")
    private final EntityManager entityManager;

    @Qualifier("firstresult_maxresults_dsl")
    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public Page<Parent> findAllBySolve1(Pageable pageable) {
        List<Long> ids = entityManager.createQuery("select p.id from Parent p", Long.class)
                                      .setFirstResult(Math.toIntExact(pageable.getOffset()))
                                      .setMaxResults(pageable.getPageSize())
                                      .getResultList();

        return new PageImpl<>(
            entityManager.createQuery("select p from Parent p left join fetch p.childs where p.id in :ids", Parent.class)
                         .setParameter("ids", ids)
                         .getResultList(),
            pageable,
            entityManager.createQuery("select count(p) from Parent p", Long.class).getSingleResult());
    }

    @Override
    public Page<Parent> findAllBySolve2(Pageable pageable) {
        List<Long> ids = jpaQueryFactory.select(parent.id)
                                        .from(parent)
                                        .offset(pageable.getOffset())
                                        .limit(pageable.getPageSize())
                                        .fetch();
                                        
        return new PageImpl<>(
            jpaQueryFactory.selectFrom(parent)
                              .leftJoin(parent.childs, child)
                              .fetchJoin()
                              .where(parent.id.in(ids))
                              .fetch(),
            pageable,
            jpaQueryFactory.select(parent.count()).from(parent).fetchOne()
        );
    }

    @Override
    public Page<ParentDto> findAllBySolve3(Pageable pageable) {
        List<Long> ids = jpaQueryFactory.select(parent.id)
                                        .from(parent)
                                        .offset(pageable.getOffset())
                                        .limit(pageable.getPageSize())
                                        .fetch();
            
                                        
        return new PageImpl<>(
            jpaQueryFactory.from(parent)
                           .leftJoin(parent.childs, child)
                           .where(parent.id.in(ids))
                           .transform(
                                GroupBy.groupBy(parent.id)
                                       .as(
                                          ParentDto.of(parent, child)
                                       )
                           ).values().stream().toList(),
            pageable,
            jpaQueryFactory.select(parent.count()).from(parent).fetchOne()
        );
    }


}
