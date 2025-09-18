package com.bai01.controller;

import com.bai01.model.dto.QuesDto;
import com.bai01.model.entity.Exam;
import com.bai01.model.entity.Question;
import com.bai01.service.ExamService;
import com.bai01.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/questions")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @Autowired
    private ExamService examService;

    @GetMapping("/exam/{id}")
    public String getAllQues(@RequestParam(name = "page",defaultValue = "0") int page,
                            @RequestParam(name = "size",defaultValue = "4") int size,
                            @PathVariable("id")long id,
                            Model model){
        Exam exam = examService.findExamById(id);
        Pageable pageable = PageRequest.of(page, size);
        List<Question> questions = questionService.findAllByExam(id);
        model.addAttribute("examTitle",exam.getTitle());
        model.addAttribute("examId",id);
        model.addAttribute("questions",questions);
        return "questions";
    }

    @GetMapping("/exam/{id}/add")
    public String addQues(@PathVariable("id")long examId,
                          Model model){
        model.addAttribute("examId",examId);
        model.addAttribute("quesDto",new QuesDto());
        return "addQues";
    }

    @PostMapping("/exam/{id}/add")
    public String addQues(@ModelAttribute("quesDto")QuesDto quesDto,
                          @PathVariable("id") long examId,
                          RedirectAttributes redirectAttributes,
                          Model model){
        boolean rs = questionService.addQuestion(examId,quesDto);
        if(rs){
            return "redirect:/questions/exam/" + examId;
        }

        model.addAttribute("examId",examId);
        model.addAttribute("quesDto",quesDto);
        return "addQues";
    }
}
