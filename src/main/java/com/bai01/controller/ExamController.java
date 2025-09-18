package com.bai01.controller;

import com.bai01.model.entity.Exam;
import com.bai01.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/exams")
public class ExamController {
    @Autowired
    private ExamService examService;

    @GetMapping
    public String getAllExams(@RequestParam(name = "page",defaultValue = "0") int page,
                              @RequestParam(name = "size",defaultValue = "5") int size,
                              Model model){
        Pageable pageable = PageRequest.of(page,size);
        Page<Exam> exams = examService.getAllExams(pageable,"");
        List<Integer> totalPages = new ArrayList<>();
        for(int i = 1; i<= exams.getTotalPages(); i++){
            totalPages.add(i);
        }
        model.addAttribute("totalPages",totalPages);
        model.addAttribute("exams",exams.getContent());
        model.addAttribute("page",page);
        model.addAttribute("exam",new Exam());
        return "exams";
    }

    @PostMapping
    public String addExam(@ModelAttribute("exam")Exam exam){
        boolean rs  = examService.addExam(exam);

        if(rs){
            return "redirect:/exams";
        }

        return "errors";
    }
}
