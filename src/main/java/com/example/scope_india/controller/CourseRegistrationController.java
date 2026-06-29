package com.example.scope_india.controller;

import com.example.scope_india.model.Register;
import com.example.scope_india.service.ServiceRegister;
import com.example.scope_india.service.emailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CourseRegistrationController {


    @Autowired
    private ServiceRegister serviceRegister;


    @Autowired
    private emailService emailService;


    @GetMapping("/register")
    public String showRegistrationForm(Model model) {

        model.addAttribute("register", new Register());
        return "register";
    }

    // --- POST Mapping to handle the submit button ---
    @PostMapping("/register")
    public String submitRegistration(@ModelAttribute("register") Register form) {


        serviceRegister.saveData(form);


        try {

            emailService.sendRegistrationConfirmation(
                    form.getEmail(),
                    form.getName(),
                    form.getCourse()
            );
        } catch (Exception e) {
            System.out.println("Email failed to send: " + e.getMessage());

        }


        return "redirect:/register";
    }


//    @GetMapping("/success")
//    public String showSuccessPage() {
//        return "success"; // You'll need to create a simple success.html template
//    }
}
