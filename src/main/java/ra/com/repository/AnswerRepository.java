package ra.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.Answer;
import ra.com.model.Question;

import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer,Long> {
    List<Answer> findByQuestionId(long questionId);
}
