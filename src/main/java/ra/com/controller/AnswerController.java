package ra.com.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.com.dto.AnswerDto;
import ra.com.model.Answer;
import ra.com.model.Question;
import ra.com.service.AnswerService;
import ra.com.service.QuestionService;

import java.util.List;

@Controller
@RequestMapping("/answer")
public class AnswerController {
    @Autowired
    private AnswerService answerService;
    @Autowired
    private QuestionService questionService;

    @GetMapping("/findall")
    public String findAll(Model model, long questionId){
        //tim ra cau hoi
        Question question = questionService.findQuestionById(questionId);
        //lay ra dsach cau tra loi cua cau hoi do
        List<Answer> listAnswer = answerService.findAll(questionId);
        model.addAttribute("listAnswer",listAnswer);
        model.addAttribute("question",question);
        return "questionDetail";
    }

    @GetMapping("/add")
    public String showFormAdd(Model model, long questionId){
        Question question = questionService.findQuestionById(questionId);
        AnswerDto answerDto = new AnswerDto();
        model.addAttribute("answerDto",answerDto);
        model.addAttribute("question",question);
        return "addAnswer";
    }

    @PostMapping("/add")
    public String addAnswer(@Valid @ModelAttribute("answerDto")AnswerDto answerDto, BindingResult bindingResult,long questionId){
        if(bindingResult.hasErrors()){
            return "addAnswer";
        }
        Answer answer = answerService.addAnswer(answerDto,questionId);
        if(answer != null){
            return "redirect:/answer/findall?questionId="+questionId;
        }else {
            return "error";
        }
    }
}
