package com.blog.firstresult_maxresults.repository.custom;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.blog.firstresult_maxresults.domain.Parent;

@Repository
public interface ParentRepositoryCustom {

    Page<Parent> findAllBySolve1(Pageable pageable);
} 
