package com.blog.firstresult_maxresults.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;

import com.blog.firstresult_maxresults.domain.Parent;
import com.blog.firstresult_maxresults.repository.custom.ParentRepositoryCustom;
import com.blog.firstresult_maxresults.repository.custom.ParentRepositoryQueryDsl;

public interface ParentRepository extends JpaRepository<Parent, Long>, ParentRepositoryCustom, ParentRepositoryQueryDsl{

    
    @EntityGraph(type = EntityGraphType.FETCH,attributePaths = {"childs"})
    Page<Parent> findAllBy(Pageable pageable);
}