package ra.com.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ra.com.model.Exam;

public interface ExamRepository extends JpaRepository<Exam,Long> {
//    Page<Exam> findByTitleContaining(String title, Pageable pageable);

    @Query("select e from Exam e where (:search is null or e.title like concat('%',:search,'%') )")
    Page<Exam> findAllAndSearch(Pageable pageable,@Param("search") String search);

//    @Query("select e from Exam e where (:search is null or e.title like concat('%', :search , '%') )")
//    Page<Exam> findAllAndSearch(@Param("search") String search,Pageable pageable);
}
