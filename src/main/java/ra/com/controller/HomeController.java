package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ra.com.model.Exam;
import ra.com.service.AnswerService;
import ra.com.service.ExamService;
import ra.com.service.QuestionService;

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
    @GetMapping
    public String home(Model model, @RequestParam(value = "page",defaultValue = "0")int page,
                       @RequestParam(value = "size" , defaultValue = "3")int size,
                       @RequestParam(value = "search" , required = false)String search){
        Pageable pageable = PageRequest.of(page,size);
        Page<Exam> listExams = examService.findExamByTitle(search,pageable);
        List<Exam> listExam = listExams.getContent();
        List<Integer> totalPage = new ArrayList<>();
        for(int i = 1; i<= listExams.getTotalPages();i++){
            totalPage.add(i);
        }
        model.addAttribute("totalPage",totalPage);
        model.addAttribute("listExam",listExam);
        model.addAttribute("search",search);
        model.addAttribute("page",page);
        model.addAttribute("size",size);
        return "home";
    }
}
