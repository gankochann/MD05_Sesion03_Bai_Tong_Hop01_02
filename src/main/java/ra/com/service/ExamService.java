package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.com.dto.ExamDto;
import ra.com.model.Exam;
import ra.com.repository.ExamRepository;

@Service
public class ExamService {
    @Autowired
    private ExamRepository examRepository;

    public Page<Exam> findAll(Pageable pageable){
        return examRepository.findAll(pageable);
    }

    public Exam addExam(ExamDto examDto){
        Exam exam = convertToExam(examDto);
        return examRepository.save(exam);
    }

    public Exam convertToExam(ExamDto examDto){
        Exam exam = new Exam(
                examDto.getId(),
                examDto.getTitle(),
                examDto.getDescription()
        );
        return exam;
    }

    public Exam findExamById(long examId){
        return examRepository.findById(examId).orElse(null);
    }

    public Page<Exam> findExamByTitle(String title,Pageable pageable){
        return examRepository.findAllAndSearch(pageable,title);
    }
}
