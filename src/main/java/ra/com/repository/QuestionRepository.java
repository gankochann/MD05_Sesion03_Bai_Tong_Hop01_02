package ra.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.Question;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByExamId(long examId);
}
