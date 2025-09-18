package com.bai01.controller;

import com.bai01.model.dto.AnswerDto;
import com.bai01.model.entity.Answer;
import com.bai01.model.entity.Question;
import com.bai01.service.AnswerService;
import com.bai01.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/answers/question/{id}")
public class AnswerController {
    @Autowired
    private AnswerService answerService;

    @Autowired
    private QuestionService questionService;

    @GetMapping
    public String getAllAnswers(@PathVariable("id")long quesId, Model model) {
        Question question = questionService.findById(quesId);
        List<Answer> answers = answerService.findByQuestion(quesId);
        model.addAttribute("answers", answers);
        model.addAttribute("quesId", quesId);
        model.addAttribute("quesContent", question.getContent());
        model.addAttribute("answerDto",new AnswerDto());
        return "questionDetails";
    }

    @PostMapping
    public String addAnswer(@PathVariable("id")long id,
                            @ModelAttribute("answerDto")AnswerDto answerDto,
                            RedirectAttributes redirectAttributes) {
        String message = answerService.saveAnswer(id, answerDto);
       redirectAttributes.addFlashAttribute("message", message);
        return "redirect:/answers/question/{id}";
    }
}
