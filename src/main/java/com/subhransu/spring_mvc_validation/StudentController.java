package com.subhransu.spring_mvc_validation;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    @Value("${departments}")
    private List<String>departments;
    @Value("${skills}")
    private List<String> languages;



    @GetMapping("/showForm")
    public String form(Model model){

       model.addAttribute("student",new Student());
       model.addAttribute("departments",departments);
       model.addAttribute("languages",languages);


       return "studentForm";


    }

    public  void addAttribute(Model model){
        model.addAttribute("departments",departments);
        model.addAttribute("languages",languages);


    }


    @PostMapping("/processForm")
    public  String showDetails(@Valid @ModelAttribute Student theStudent , BindingResult bindingResult,Model model){


        if(bindingResult.hasErrors()){
            addAttribute(model);


            return "studentForm";
        }else{
            return  "studentDetails";
        }



    }


    @InitBinder
    public void inItBinder(WebDataBinder binder){
        StringTrimmerEditor trimmerEditor=new StringTrimmerEditor(true);
        //applied on every String field in your class

        binder.registerCustomEditor(String.class,trimmerEditor);

    }

}
