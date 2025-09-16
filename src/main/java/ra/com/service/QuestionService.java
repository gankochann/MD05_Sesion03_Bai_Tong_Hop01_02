package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.dto.QuestionDto;
import ra.com.model.Exam;
import ra.com.model.Question;
import ra.com.repository.QuestionRepository;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private ExamService examService;
    public List<Question> findByExamId(long examId){
        return questionRepository.findByExamId(examId);
    }
    public Question convertToQuestion(QuestionDto questionDto, long examId){
        Exam exam = examService.findExamById(examId);
        Question question = new Question(
                questionDto.getId(),
                exam,
                questionDto.getContent()
        );
        return question;
    }

    public Question addQuestion(QuestionDto questionDto,long examId){
        Question question = convertToQuestion(questionDto,examId);
        return questionRepository.save(question);
    }

    public Question findQuestionById(long questionId){
        return questionRepository.findById(questionId).orElse(null);
    }

}
