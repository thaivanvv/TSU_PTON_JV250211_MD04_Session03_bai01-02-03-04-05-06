package com.bai01.controller;

import com.bai01.model.entity.Exam;
import com.bai01.model.entity.Question;
import com.bai01.service.AnswerService;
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
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private ExamService examService;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private AnswerService answerService;

    private List<Question> questions;
    private int indexQuestion = 0;
    private int trueAnswer = 0;
    private int falseAnswer = 0;

    @GetMapping
    public String home(Model model,
                       @RequestParam(name = "page",defaultValue = "0")int page,
                       @RequestParam(name = "size",defaultValue = "5")int size,
                       @RequestParam(name = "search",defaultValue = "",required = false)String search){
        indexQuestion = 0;
        trueAnswer = 0;
        falseAnswer = 0;

        Pageable pageable = PageRequest.of(page,size);
        Page<Exam> exams = examService.getAllExams(pageable,search);
        List<Integer> totalPages = new ArrayList<>();
        for(int i = 1; i <= exams.getTotalPages(); i++){
            totalPages.add(i);
        }

        model.addAttribute("exams",exams.getContent());
        model.addAttribute("totalPages",totalPages);
        model.addAttribute("page",page);
        model.addAttribute("search",search);
        return "home";
    }

    @GetMapping("/play/{id}")
    public String play(@PathVariable("id") int examId,
                       Model model,
                       RedirectAttributes redirectAttributes){
        if(indexQuestion == 0){
            questions = questionService.findAllByExam(examId);
        }

        if(questions.isEmpty()){
            redirectAttributes.addFlashAttribute("message","Question not found");
            return "redirect:/home";
        }

        Question currentQues = questions.get(indexQuestion);
        model.addAttribute("currentQuestion",currentQues);
        indexQuestion++;
        model.addAttribute("examId",examId);
        model.addAttribute("answers",answerService.findByQuestion(currentQues.getId()));
        return "play";
    }

    @PostMapping("/play/{id}")
    public String play(@PathVariable("id")long examId,
                       @RequestParam(name = "answer")String answer,Model model,
                       RedirectAttributes redirectAttributes){
        String message  = "";
        if(answer.equals("true")){
            trueAnswer++;
            message = "Corrected Answer";
        } else {
            falseAnswer++;
            message = "Fail answer";
        }
        if (indexQuestion == questions.size()) {

            model.addAttribute("message", message);
            model.addAttribute("trueAnswer", trueAnswer);
            model.addAttribute("falseAnswer", falseAnswer);
            model.addAttribute("totalQuestion", questions.size());
            indexQuestion = 0;
            trueAnswer = 0;
            falseAnswer = 0;
            return "result";
        }
        redirectAttributes.addFlashAttribute("message", message);
        return "redirect:/home/play" + examId;
    }
}
