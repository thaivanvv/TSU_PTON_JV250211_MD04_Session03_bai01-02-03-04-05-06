package com.bai01.service;

import com.bai01.model.dto.AnswerDto;
import com.bai01.model.entity.Answer;

import java.util.List;

public interface AnswerService {
    List<Answer> findByQuestion(Long quesId);
    String saveAnswer(Long quesId,AnswerDto answerDto);
}
