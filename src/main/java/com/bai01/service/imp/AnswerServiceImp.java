package com.bai01.service.imp;

import com.bai01.model.dto.AnswerDto;
import com.bai01.model.entity.Answer;
import com.bai01.model.entity.Question;
import com.bai01.repository.AnswerRepository;
import com.bai01.service.AnswerService;
import com.bai01.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnswerServiceImp implements AnswerService {
    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private QuestionService questionService;

    @Override
    public List<Answer> findByQuestion(Long quesId) {
        return answerRepository.findAllByQuestionId(quesId);
    }

    @Override
    public String saveAnswer(Long quesId,AnswerDto answerDto) {
        List<Answer> answers = answerRepository.findAll();
        if(answers.size()>4){
            return "Khong the them dap an";
        }
        Question question = questionService.findById(quesId);
        Answer answer = new Answer(
                0,
                question,
                answerDto.getContent(),
                answerDto.isCorrect()
        );
        try{
            answerRepository.save(answer);
            return "them thanh cong";
        } catch(Exception e){
            e.printStackTrace();
        }
        return "Loi ! khong the them";
    }
}
