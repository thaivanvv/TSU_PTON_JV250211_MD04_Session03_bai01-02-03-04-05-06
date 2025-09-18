package com.bai01.service.imp;

import com.bai01.model.entity.Exam;
import com.bai01.repository.ExamRepository;
import com.bai01.service.ExamService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ExamServiceImp implements ExamService {
    @Autowired
    private ExamRepository examRepository;
    @Override
    public Page<Exam> getAllExams(Pageable pageable,String search) {
        return examRepository.findAllAndSearch(pageable,search);
    }

    @Override
    public Exam findExamById(long id) {
        return examRepository.findById(id).orElse(null);
    }

    @Transactional
    @Override
    public boolean addExam(Exam exam) {
        try{
            examRepository.save(exam);
            return true;
        } catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
