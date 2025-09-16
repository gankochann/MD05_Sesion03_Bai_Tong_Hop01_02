package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.stereotype.Service;
import ra.com.dto.AnswerDto;
import ra.com.model.Answer;
import ra.com.model.Question;
import ra.com.repository.AnswerRepository;

import java.util.List;

@Service
public class AnswerService {
    @Autowired
    private AnswerRepository answerRepository;
    @Autowired
    private QuestionService questionService;
    public List<Answer> findAll(long questionId){
        return answerRepository.findByQuestionId(questionId);
    }

    public Answer convertToAnswer(AnswerDto answerDto, long questionId){
        Question question = questionService.findQuestionById(questionId);
        Answer answer = new Answer(
                answerDto.getId(),
                question,
                answerDto.getContent(),
                answerDto.getIsCorrect()
        );
        return answer;
    }

    public Answer addAnswer(AnswerDto answerDto,long questionId){
        Answer answer = convertToAnswer(answerDto,questionId);
        return answerRepository.save(answer);
    }
}
