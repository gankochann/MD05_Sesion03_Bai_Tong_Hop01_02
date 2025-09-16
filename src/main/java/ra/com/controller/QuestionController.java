package ra.com.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.com.dto.QuestionDto;
import ra.com.model.Exam;
import ra.com.model.Question;
import ra.com.service.ExamService;
import ra.com.service.QuestionService;

import java.util.List;

@Controller
@RequestMapping("/question")
public class QuestionController {
    @Autowired
    private QuestionService questionService;
    @Autowired
    private ExamService examService;

    @GetMapping("/findall")
    public String listQuestions(Model model , long examId){
        Exam exam = examService.findExamById(examId);
        List<Question> listQuestions = questionService.findByExamId(examId);
        model.addAttribute("listQuestions",listQuestions);
        model.addAttribute("exam",exam);
        return "questionList";
    }

    @GetMapping("/add")
    public String showFormAddQuestion(Model model,long examId){
        Exam exam = examService.findExamById(examId);
        QuestionDto questionDto = new QuestionDto();
        model.addAttribute("exam",exam);
        model.addAttribute("questionDto",questionDto);
        return "addQuestion";
    }

    @PostMapping("/add")
    public String addQuestion(@Valid @ModelAttribute("questionDto")QuestionDto questionDto, BindingResult bindingResult,long examId){
        if(bindingResult.hasErrors()){
            return "addQuestion";
        }
        Question question = questionService.addQuestion(questionDto,examId);
        if(question != null){
            return "redirect:/question/findall?examId="+examId;
        }else {
            return "error";
        }
    }
}
