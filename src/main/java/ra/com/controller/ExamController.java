package ra.com.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.com.dto.ExamDto;
import ra.com.model.Exam;
import ra.com.service.ExamService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/exam")
public class ExamController {
    @Autowired
    private ExamService examService;
    @GetMapping
    public String ShowListExam(Model model,
                               @RequestParam(name = "page",defaultValue = "0") int page,
                                @RequestParam(name = "size", defaultValue = "3") int size){
        Pageable pageable = PageRequest.of(page,size);
        Page<Exam> list = examService.findAll(pageable);
        List<Integer> totalPage = new ArrayList<>();
        for (int i = 1; i<= list.getTotalPages(); i++){
            totalPage.add(i);
        }
        model.addAttribute("size", size);
        model.addAttribute("page",page);
        model.addAttribute("list", list.getContent());
        model.addAttribute("totalPage",totalPage);
        return "examList";
    }

    @GetMapping("/add")
    public String showFormExam(Model model){
      ExamDto examDto = new ExamDto();
      model.addAttribute("examDto",examDto);
      return "addExam";
    }
    @PostMapping("/add")
    public String addExam(@Valid @ModelAttribute("examDto")ExamDto examDto, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            return "addExam";
        }
        Exam exam = examService.addExam(examDto);
        if(exam != null){
            return "redirect:/exam";
        }else {
            return "error";
        }

    }


}
