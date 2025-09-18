package com.bai01.service.imp;

import com.bai01.model.dto.QuesDto;
import com.bai01.model.entity.Exam;
import com.bai01.model.entity.Question;
import com.bai01.repository.QuestionRepository;
import com.bai01.service.ExamService;
import com.bai01.service.QuestionService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImp implements QuestionService {
    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private ExamService examService;

    @Override
    public List<Question> findAllByExam(long examId) {
        return questionRepository.findAllByExamId(examId);
    }

    @Transactional
    @Override
    public boolean addQuestion(Long examId, QuesDto quesDto) {
        Exam exam = examService.findExamById(examId);
        Question question = new Question(
                0,
                exam,
                quesDto.getContent()
        );
        try {
            questionRepository.save(question);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Question findById(Long id) {
        return questionRepository.findById(id).orElse(null);
    }
}
