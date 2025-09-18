package com.bai01.service;

import com.bai01.model.entity.Exam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ExamService {
    Page<Exam> getAllExams(Pageable pageable,String search);
    Exam findExamById(long id);
    boolean addExam(Exam exam);
}
