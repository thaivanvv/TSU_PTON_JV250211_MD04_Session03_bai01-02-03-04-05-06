package com.bai01.repository;

import com.bai01.model.entity.Exam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamRepository extends JpaRepository<Exam,Long> {
    Exam findExamById(long id);

    @Query("select e from Exam e where (:search is null or e.title like concat('%',:search,'%') )")
    Page<Exam> findAllAndSearch(Pageable pageable, @Param("search") String search);
}
