package com.example.scope_india.controller;

import com.example.scope_india.model.Register;
import com.example.scope_india.service.ServiceRegister;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

//    @Autowired
//    private ServiceRegister serviceRegister;
//
//    @GetMapping("/register")
//    public String showForm(Model model){
//        model.addAttribute("register", new Register());
//        return "register";   // register.html
//    }
//
//    @PostMapping("/register")
//    public String saveForm(@ModelAttribute Register reg){
//        serviceRegister.saveData(reg);
//        return "redirect:/register";   // success.html page
//    }
    @GetMapping("/")
    public String home(){
        return "index";
}
    @GetMapping("/Course")
    public String course() {
        return "Course"; // course.html
    }
    @GetMapping("/about")
    public String about() {
        return "about"; // course.html
    }
    @GetMapping("/contact")
    public String contact() {
        return "contact"; // course.html
    }
    @GetMapping("/placements")
    public String placement() {
        return "placement"; // course.html
    }
}

