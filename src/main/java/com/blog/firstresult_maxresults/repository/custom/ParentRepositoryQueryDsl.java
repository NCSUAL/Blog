package com.blog.firstresult_maxresults.repository.custom;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.blog.firstresult_maxresults.domain.Parent;
import com.blog.firstresult_maxresults.dto.ParentDto;

@Repository
public interface ParentRepositoryQueryDsl {

    Page<Parent> findAllBySolve2(Pageable pageable);

    Page<ParentDto> findAllBySolve3(Pageable pageable);
} 