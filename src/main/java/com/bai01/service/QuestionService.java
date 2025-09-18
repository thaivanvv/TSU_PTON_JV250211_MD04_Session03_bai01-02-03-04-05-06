package com.bai01.service;

import com.bai01.model.dto.QuesDto;
import com.bai01.model.entity.Exam;
import com.bai01.model.entity.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface QuestionService {
    List<Question> findAllByExam(long examId);
    boolean addQuestion(Long examId, QuesDto quesDto);
    Question findById(Long id);
}
