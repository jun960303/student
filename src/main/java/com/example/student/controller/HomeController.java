package com.example.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.example.student.dto.StudentDTO;
import org.springframework.web.bind.annotation.RequestParam;




@Log4j2
@Controller
public class HomeController {
    
    @GetMapping("/")
    public String getHome(@ModelAttribute(value = "loginDto") StudentDTO loginDto) {
        return "main";
    }  
    
}
